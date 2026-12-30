const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_uid_123";
const BOB_UID = "bob_uid_456";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function validProfilePayload(uid, level = "A1", now = new Date(Date.now() - 2000)) {
  return {
    userId: uid,
    cefrLevel: level,
    displayName: "Minh",
    createdAt: now,
    updatedAt: now,
  };
}

function validWordPayload(uid, now = new Date(Date.now() - 2000)) {
  return {
    userId: uid,
    finnish: "talo",
    vietnamese: "ngôi nhà",
    wordType: "Danh từ",
    keyForms: "Nom: talo | Gen: talon | Part: taloa | Ill: taloon | Part pl: taloja",
    spokenForm: "talo",
    exampleSentence: "Asun isossa talossa. (Tôi sống trong một ngôi nhà lớn.)",
    notes: "Không có biến đổi phụ âm k-p-t.",
    masteryLevel: 0,
    reviewCount: 0,
    createdAt: now,
    updatedAt: now,
  };
}

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

// --- UNAUTHENTICATED ACCESS DENIAL ---

test("Unauthenticated user cannot read or write user profiles or words", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set(validProfilePayload(ALICE_UID))
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("words").get()
  );
  await assertFails(
    unauthDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("words")
      .doc("word_1")
      .set(validWordPayload(ALICE_UID))
  );
});

// --- USER PROFILE TESTS ---

test("Owner can create, read, and update CEFR level on their profile", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const profileRef = aliceDb.collection("users").doc(ALICE_UID);

  await assertSucceeds(profileRef.set(validProfilePayload(ALICE_UID, "A1")));
  await assertSucceeds(profileRef.get());

  // Partial update: level change only
  await assertSucceeds(
    profileRef.update({
      cefrLevel: "B1",
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject invalid CEFR level
  await assertFails(
    profileRef.update({
      cefrLevel: "C2",
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject ghost field (shadow update)
  await assertFails(
    profileRef.update({
      cefrLevel: "B2",
      isAdmin: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject immutable createdAt modification
  await assertFails(
    profileRef.update({
      cefrLevel: "A2",
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );
});

test("Cross-user access to profiles and listing /users is strictly denied", async () => {
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    await ctx.firestore().collection("users").doc(BOB_UID).set(validProfilePayload(BOB_UID));
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(aliceDb.collection("users").get());
  await assertFails(aliceDb.collection("users").doc(BOB_UID).get());
  await assertFails(
    aliceDb.collection("users").doc(BOB_UID).update({
      cefrLevel: "B2",
      updatedAt: new Date(Date.now() - 500),
    })
  );
  // Identity spoofing on create
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).set(validProfilePayload(BOB_UID))
  );
});

// --- SAVED WORDS & FLASHCARDS TESTS ---

test("Owner can create, list, review, edit, and delete saved words", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const wordsCol = aliceDb.collection("users").doc(ALICE_UID).collection("words");
  const wordRef = wordsCol.doc("word_1");

  // List empty subcollection succeeds (matches Kotlin observeWords query)
  await assertSucceeds(wordsCol.orderBy("createdAt", "desc").get());

  // Create valid word (no @DocumentId `id` field in payload)
  await assertSucceeds(wordRef.set(validWordPayload(ALICE_UID)));

  // List populated subcollection succeeds
  await assertSucceeds(wordsCol.orderBy("createdAt", "desc").get());

  // Action 1: Flashcard review partial update
  await assertSucceeds(
    wordRef.update({
      masteryLevel: 2,
      reviewCount: 1,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Action 2: Edit vocabulary entry details
  await assertSucceeds(
    wordRef.update({
      finnish: "talo",
      vietnamese: "ngôi nhà, căn nhà",
      wordType: "Danh từ",
      keyForms: "Nom: talo | Gen: talon",
      spokenForm: "talo",
      exampleSentence: "Tämä on minun taloni.",
      notes: "Từ vựng cơ bản A1",
      updatedAt: new Date(Date.now() - 400),
    })
  );

  // Delete succeeds
  await assertSucceeds(wordRef.delete());
});

test("SavedWord validation rejects bad payloads, extra keys, future timestamps, and cross-user access", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const wordsCol = aliceDb.collection("users").doc(ALICE_UID).collection("words");

  // Reject extra @DocumentId `id` field
  await assertFails(
    wordsCol.doc("word_extra_id").set({
      id: "word_extra_id",
      ...validWordPayload(ALICE_UID),
    })
  );

  // Reject future timestamp
  await assertFails(
    wordsCol.doc("word_future").set(
      validWordPayload(ALICE_UID, new Date(Date.now() + 60000))
    )
  );

  // Reject empty finnish word
  await assertFails(
    wordsCol.doc("word_empty").set({
      ...validWordPayload(ALICE_UID),
      finnish: "",
    })
  );

  // Reject masteryLevel out of range (4 > 3)
  await assertFails(
    wordsCol.doc("word_bad_mastery").set({
      ...validWordPayload(ALICE_UID),
      masteryLevel: 4,
    })
  );

  // Cross-user isolation
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    await ctx
      .firestore()
      .collection("users")
      .doc(BOB_UID)
      .collection("words")
      .doc("bob_word")
      .set(validWordPayload(BOB_UID));
  });

  const bobWordsCol = aliceDb.collection("users").doc(BOB_UID).collection("words");
  await assertFails(bobWordsCol.get());
  await assertFails(bobWordsCol.doc("bob_word").get());
  await assertFails(
    bobWordsCol.doc("bob_word").update({
      masteryLevel: 3,
      reviewCount: 5,
      updatedAt: new Date(Date.now() - 500),
    })
  );
  await assertFails(bobWordsCol.doc("bob_word").delete());
});

// --- SHARED AI CACHE TESTS ---

function validSharedCachePayload(uid, kind = "sentence_analysis", now = new Date(Date.now() - 2000)) {
  return {
    kind,
    payloadJson: JSON.stringify({ naturalTranslationVi: "Không quân đã bắn hạ..." }),
    levelCode: "B1",
    createdBy: uid,
    createdAt: now,
  };
}

test("Shared AI cache denies unauthenticated read/write and prevents listing", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const cacheKey = "sentence_analysis_abc123def456";
  await assertFails(unauthDb.collection("shared_ai_cache").doc(cacheKey).get());
  await assertFails(
    unauthDb
      .collection("shared_ai_cache")
      .doc(cacheKey)
      .set(validSharedCachePayload(ALICE_UID))
  );

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(aliceDb.collection("shared_ai_cache").get());
});

test("Shared AI cache allows signed-in create & cross-user get, but blocks update and delete", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const cacheKey = "youtube_chunk_dQw4w9WgXcQ_0";

  // Alice creates a cache entry
  await assertSucceeds(
    aliceDb
      .collection("shared_ai_cache")
      .doc(cacheKey)
      .set(validSharedCachePayload(ALICE_UID, "youtube_chunk"))
  );

  // Alice and Bob can both read it (0 AI call reuse)
  await assertSucceeds(aliceDb.collection("shared_ai_cache").doc(cacheKey).get());
  await assertSucceeds(bobDb.collection("shared_ai_cache").doc(cacheKey).get());

  // Neither Bob nor Alice can overwrite/poison or delete it
  await assertFails(
    bobDb.collection("shared_ai_cache").doc(cacheKey).update({ payloadJson: "{\"poison\":true}" })
  );
  await assertFails(
    aliceDb.collection("shared_ai_cache").doc(cacheKey).update({ payloadJson: "{\"edited\":true}" })
  );
  await assertFails(bobDb.collection("shared_ai_cache").doc(cacheKey).delete());
  await assertFails(aliceDb.collection("shared_ai_cache").doc(cacheKey).delete());
});

test("Shared AI cache rejects spoofed owner, unknown kind, extra fields, oversized payload, or future timestamp", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const col = aliceDb.collection("shared_ai_cache");

  // Spoofed createdBy
  await assertFails(
    col.doc("cache_spoof").set(validSharedCachePayload(BOB_UID))
  );

  // Unknown kind
  await assertFails(
    col.doc("cache_bad_kind").set(validSharedCachePayload(ALICE_UID, "arbitrary_blob"))
  );

  // Extra unexpected field
  await assertFails(
    col.doc("cache_extra").set({
      ...validSharedCachePayload(ALICE_UID),
      extra: "nope",
    })
  );

  // Oversized payload (> 80000 chars)
  await assertFails(
    col.doc("cache_big").set({
      ...validSharedCachePayload(ALICE_UID),
      payloadJson: "a".repeat(80005),
    })
  );

  // Future timestamp
  await assertFails(
    col.doc("cache_future").set(
      validSharedCachePayload(ALICE_UID, "sentence_analysis", new Date(Date.now() + 60000))
    )
  );
});

