package com.example.praktek_1

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

class PreferenceManager(context: Context) {
    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()

    private val prefs = EncryptedSharedPreferences.create(
        context,
        "SecurePrefs",
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    fun saveLogin(username: String) {
        prefs.edit().putString("username", username)
            .putBoolean("isLoggedIn", true)
            .apply()
    }

    fun getUsername(): String = prefs.getString("username", "") ?: ""
    fun isLoggedIn(): Boolean = prefs.getBoolean("isLoggedIn", false)
    fun logout() {
        prefs.edit().clear().apply()
    }
}
