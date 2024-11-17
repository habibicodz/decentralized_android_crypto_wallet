package com.habibicodz.decentralizedwallet.utils

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import com.habibicodz.decentralizedwallet.R

object PreferenceUtil {
    fun getSharedPreferences (context: Context): SharedPreferences {
        val applicationContext: Context = context.applicationContext
        return applicationContext.getSharedPreferences(applicationContext.getString(R.string.app_name), Context.MODE_PRIVATE)
    }

    fun getPrivateKey (context: Context): String? {
        val applicationContext: Context = context.applicationContext
        return getSharedPreferences(context.applicationContext).getString(applicationContext.getString(R.string.private_key_prefs), null)
    }

    fun savePrivateKey(context: Context, privateKeyHex: String) {
        val applicationContext: Context = context.applicationContext
        return getSharedPreferences(applicationContext).edit {
            putString(applicationContext.getString(R.string.private_key_prefs), privateKeyHex)
        }
    }
}