package com.habibicodz.decentralizedwallet.repositories

import android.content.Context
import androidx.datastore.dataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStoreFile

class WalletRepository(context: Context) {
    private lateinit var applicationContext: Context

    init {
        applicationContext = context.applicationContext
    }

    fun getWallets() {

    }


    companion object {
        private const val WALLETS_FILE_NAME = "wallets_file"
        private var INSTANCE: WalletRepository? = null
        fun getInstance(context: Context): WalletRepository {
            synchronized(this) {
                if (INSTANCE == null) {
                    INSTANCE = WalletRepository(context.applicationContext)
                }

                return INSTANCE!!
            }
        }
    }
}