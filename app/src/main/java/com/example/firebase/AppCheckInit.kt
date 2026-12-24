package com.example.firebase

import android.content.Context
import android.content.Intent
import android.util.Log
import com.example.BuildConfig
import com.google.firebase.FirebaseApp
import com.google.firebase.appcheck.FirebaseAppCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory
import com.google.firebase.appcheck.playintegrity.PlayIntegrityAppCheckProviderFactory

private const val TAG = "AppCheckInit"

// App Check contract keys used by Firebase SDK and AI Studio test harness.
private const val DEBUG_TOKEN_EXTRA = "FIREBASE_APPCHECK_DEBUG_TOKEN"
private const val DEBUG_STORE_PREFIX = "com.google.firebase.appcheck.debug.store."
private const val DEBUG_SECRET_KEY = "com.google.firebase.appcheck.debug.DEBUG_SECRET"

/**
 * Configures Firebase App Check before UI, ViewModels, or any Firebase call.
 *
 * - If launched in DEBUG by the AI Studio streaming emulator / test harness with an explicit
 *   FIREBASE_APPCHECK_DEBUG_TOKEN intent extra: persists the secret synchronously via commit()
 *   and installs DebugAppCheckProviderFactory so automated/preview runs succeed.
 * - On all real devices (both sideloaded APKs outside Google Play and Play/Release builds):
 *   installs PlayIntegrityAppCheckProviderFactory automatically so friends can install the APK,
 *   sign in with Google, and use AI immediately with zero manual tokens or API keys.
 */
fun configureAppCheck(context: Context, intent: Intent?) {
    try {
        if (FirebaseApp.getApps(context).isEmpty()) {
            FirebaseApp.initializeApp(context)
        }

        val injectedDebugToken = if (BuildConfig.DEBUG) {
            intent?.getStringExtra(DEBUG_TOKEN_EXTRA)?.takeIf { it.isNotBlank() }
        } else {
            null
        }

        if (injectedDebugToken != null) {
            val persistenceKey = FirebaseApp.getInstance().persistenceKey
            val prefs = context.getSharedPreferences(
                "$DEBUG_STORE_PREFIX$persistenceKey",
                Context.MODE_PRIVATE
            )
            // CRITICAL: synchronous commit() so DebugAppCheckProviderFactory reads the token immediately.
            prefs.edit()
                .putString(DEBUG_SECRET_KEY, injectedDebugToken)
                .commit()

            FirebaseAppCheck.getInstance().installAppCheckProviderFactory(
                DebugAppCheckProviderFactory.getInstance()
            )
            Log.d(TAG, "DebugAppCheckProviderFactory installed via harness Intent token.")
        } else {
            FirebaseAppCheck.getInstance().installAppCheckProviderFactory(
                PlayIntegrityAppCheckProviderFactory.getInstance()
            )
            Log.d(TAG, "PlayIntegrityAppCheckProviderFactory installed.")
        }
    } catch (e: Exception) {
        Log.e(TAG, "Failed to initialize Firebase App Check", e)
    }
}
