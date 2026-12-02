package com.example

import android.app.Application
import android.content.Context
import android.util.Log
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions

private const val TAG = "SacredWisdomApp"

/**
 * Ensures the default [FirebaseApp] is initialized exactly once in the current process.
 *
 * Normally [com.google.firebase.provider.FirebaseInitProvider] initializes Firebase from
 * google-services.json resources before Application.onCreate(). This helper avoids duplicate
 * initialization by checking [FirebaseApp.getApps] first and provides a safe resource lookup
 * fallback using [Context.getPackageName] if the default provider returned null.
 */
fun ensureFirebaseInitialized(context: Context): FirebaseApp? {
  val appContext = context.applicationContext ?: context
  val existing = FirebaseApp.getApps(appContext)
  if (existing.isNotEmpty()) {
    return existing.firstOrNull { it.name == FirebaseApp.DEFAULT_APP_NAME } ?: FirebaseApp.getInstance()
  }

  val defaultApp = FirebaseApp.initializeApp(appContext)
  if (defaultApp != null) {
    Log.d(TAG, "FirebaseApp initialized via default resource options.")
    return defaultApp
  }

  // Fallback: read generated google-services string resources directly from appContext.packageName
  val appId = readStringResource(appContext, "google_app_id")
  val apiKey = readStringResource(appContext, "google_api_key")
  if (appId.isNullOrBlank() || apiKey.isNullOrBlank()) {
    Log.e(
      TAG,
      "Cannot initialize FirebaseApp: google_app_id or google_api_key missing for ${appContext.packageName}.",
    )
    return null
  }

  val builder =
    FirebaseOptions.Builder()
      .setApplicationId(appId)
      .setApiKey(apiKey)

  readStringResource(appContext, "project_id")?.takeIf { it.isNotBlank() }?.let {
    builder.setProjectId(it)
  }
  readStringResource(appContext, "gcm_defaultSenderId")?.takeIf { it.isNotBlank() }?.let {
    builder.setGcmSenderId(it)
  }
  readStringResource(appContext, "google_storage_bucket")?.takeIf { it.isNotBlank() }?.let {
    builder.setStorageBucket(it)
  }
  readStringResource(appContext, "firebase_database_url")?.takeIf { it.isNotBlank() }?.let {
    builder.setDatabaseUrl(it)
  }

  return try {
    FirebaseApp.initializeApp(appContext, builder.build()).also {
      Log.d(TAG, "FirebaseApp initialized via package resource fallback.")
    }
  } catch (e: IllegalStateException) {
    // Another thread initialized [DEFAULT] concurrently
    FirebaseApp.getApps(appContext).firstOrNull()
  }
}

private fun readStringResource(context: Context, name: String): String? {
  val resId = context.resources.getIdentifier(name, "string", context.packageName)
  return if (resId != 0) context.getString(resId) else null
}

class SacredWisdomApplication : Application() {
  override fun onCreate() {
    super.onCreate()
    ensureFirebaseInitialized(this)
  }
}
