package com.example.data

import android.content.Context
import com.example.R
import com.example.firebase.OperationType
import com.example.firebase.handleFirestoreError
import com.example.model.CefrLevel
import com.example.model.SavedWord
import com.example.model.UserProfile
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class FirestoreRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireMatchingUserId(expectedUserId: String): String {
        val uid = auth.currentUser?.uid
            ?: throw IllegalStateException("Vui lòng đăng nhập Google trước khi truy cập dữ liệu.")
        check(uid == expectedUserId) { "Tài khoản đang đăng nhập đã thay đổi." }
        return uid
    }

    fun observeUserProfile(userId: String): Flow<UserProfile?> {
        val path = "users/$userId"
        return db.collection("users").document(userId)
            .snapshots()
            .map { snapshot ->
                if (snapshot.exists()) {
                    snapshot.toObject(
                        UserProfile::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                } else {
                    null
                }
            }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val exceptionToLog = firestoreError ?: (error as? Exception)
                if (exceptionToLog != null && auth.currentUser?.uid == userId) {
                    handleFirestoreError(exceptionToLog, OperationType.GET, path)
                }
                throw error
            }
    }

    suspend fun createUserProfile(
        userId: String,
        level: CefrLevel,
        displayName: String
    ): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireMatchingUserId(userId)
            val cleanName = displayName.trim().take(80)
            val payload = mutableMapOf<String, Any>(
                "userId" to uid,
                "cefrLevel" to level.code,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (cleanName.isNotEmpty()) {
                payload["displayName"] = cleanName
            }
            db.collection("users").document(uid).set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun updateUserLevel(userId: String, level: CefrLevel): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireMatchingUserId(userId)
            db.collection("users").document(uid)
                .update(
                    mapOf(
                        "cefrLevel" to level.code,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
                .await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    fun observeSavedWords(userId: String): Flow<List<SavedWord>> {
        val path = "users/$userId/words"
        return db.collection("users").document(userId).collection("words")
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .snapshots()
            .map { snapshot ->
                snapshot.toObjects(
                    SavedWord::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )
            }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val exceptionToLog = firestoreError ?: (error as? Exception)
                if (exceptionToLog != null && auth.currentUser?.uid == userId) {
                    handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                }
                throw error
            }
    }

    suspend fun addWord(
        userId: String,
        finnish: String,
        vietnamese: String,
        wordType: String = "",
        keyForms: String = "",
        spokenForm: String = "",
        exampleSentence: String = "",
        notes: String = ""
    ): Result<String> {
        var docPath = "users/$userId/words"
        return try {
            val uid = requireMatchingUserId(userId)
            val cleanFi = finnish.trim().take(120)
            val cleanVi = vietnamese.trim().take(300)
            require(cleanFi.isNotEmpty()) { "Từ tiếng Phần Lan không được để trống." }
            require(cleanVi.isNotEmpty()) { "Nghĩa tiếng Việt không được để trống." }

            val docRef = db.collection("users").document(uid).collection("words").document()
            docPath = docRef.path
            val payload = mapOf<String, Any>(
                "userId" to uid,
                "finnish" to cleanFi,
                "vietnamese" to cleanVi,
                "wordType" to wordType.trim().take(60),
                "keyForms" to keyForms.trim().take(600),
                "spokenForm" to spokenForm.trim().take(200),
                "exampleSentence" to exampleSentence.trim().take(400),
                "notes" to notes.trim().take(600),
                "masteryLevel" to 0L,
                "reviewCount" to 0L,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(docRef.id)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun updateWordDetails(
        userId: String,
        wordId: String,
        finnish: String,
        vietnamese: String,
        wordType: String,
        keyForms: String,
        spokenForm: String,
        exampleSentence: String,
        notes: String
    ): Result<Unit> {
        val docPath = "users/$userId/words/$wordId"
        return try {
            val uid = requireMatchingUserId(userId)
            require(wordId.isNotBlank()) { "Thiếu mã từ vựng." }
            val cleanFi = finnish.trim().take(120)
            val cleanVi = vietnamese.trim().take(300)
            require(cleanFi.isNotEmpty()) { "Từ tiếng Phần Lan không được để trống." }
            require(cleanVi.isNotEmpty()) { "Nghĩa tiếng Việt không được để trống." }

            db.collection("users").document(uid).collection("words").document(wordId)
                .update(
                    mapOf<String, Any>(
                        "finnish" to cleanFi,
                        "vietnamese" to cleanVi,
                        "wordType" to wordType.trim().take(60),
                        "keyForms" to keyForms.trim().take(600),
                        "spokenForm" to spokenForm.trim().take(200),
                        "exampleSentence" to exampleSentence.trim().take(400),
                        "notes" to notes.trim().take(600),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
                .await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun recordFlashcardReview(
        userId: String,
        wordId: String,
        newMasteryLevel: Long,
        newReviewCount: Long
    ): Result<Unit> {
        val docPath = "users/$userId/words/$wordId"
        return try {
            val uid = requireMatchingUserId(userId)
            require(wordId.isNotBlank()) { "Thiếu mã từ vựng." }
            val boundedMastery = newMasteryLevel.coerceIn(0L, 3L)
            val boundedCount = newReviewCount.coerceIn(0L, 100_000L)

            db.collection("users").document(uid).collection("words").document(wordId)
                .update(
                    mapOf<String, Any>(
                        "masteryLevel" to boundedMastery,
                        "reviewCount" to boundedCount,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
                .await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteWord(userId: String, wordId: String): Result<Unit> {
        val docPath = "users/$userId/words/$wordId"
        return try {
            val uid = requireMatchingUserId(userId)
            require(wordId.isNotBlank()) { "Thiếu mã từ vựng." }
            db.collection("users").document(uid).collection("words").document(wordId)
                .delete()
                .await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    /**
     * Permanently deletes all user-owned Firestore data: all saved words in batches + the user profile doc.
     */
    suspend fun deleteAllUserData(userId: String): Result<Unit> {
        val rootPath = "users/$userId"
        return try {
            val uid = requireMatchingUserId(userId)
            val wordsCol = db.collection("users").document(uid).collection("words")
            while (true) {
                val snapshot = wordsCol.limit(400).get().await()
                if (snapshot.isEmpty) break
                val batch = db.batch()
                snapshot.documents.forEach { doc -> batch.delete(doc.reference) }
                batch.commit().await()
            }
            db.collection("users").document(uid).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, rootPath)
            Result.failure(e)
        }
    }
}
