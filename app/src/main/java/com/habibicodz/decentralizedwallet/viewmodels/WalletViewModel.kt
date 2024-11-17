package com.habibicodz.decentralizedwallet.viewmodels

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.habibicodz.decentralizedwallet.encoding.EncodingUtil
import com.habibicodz.decentralizedwallet.repositories.network.BitcoinRepository
import com.habibicodz.decentralizedwallet.utils.BitcoinUtil
import com.habibicodz.decentralizedwallet.utils.PreferenceUtil
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class WalletViewModel(private val application: Application): AndroidViewModel(application) {
    private val _showPrivateKey = MutableStateFlow<String?>(null)
    val showPrivateKey = _showPrivateKey.asStateFlow()

    private val _showPublicKey = MutableStateFlow<String?>(null)
    val showPublicKey = _showPublicKey.asStateFlow()

    fun showPublicKey () {
        viewModelScope.launch(Dispatchers.IO) {
            val privateKeyHex = PreferenceUtil.getPrivateKey(application.applicationContext)
            val privateKeyBytes = EncodingUtil.Hex.decode(privateKeyHex!!)
            val publicKey = BitcoinRepository.getInstance().getMainNetAddressFromPrivateKey(privateKeyBytes)
            _showPublicKey.emit(publicKey)
        }
    }

    fun hidePublicKey () {
        viewModelScope.launch {
            _showPublicKey.emit(null)
        }
    }

    fun showPrivateKey () {
        viewModelScope.launch(Dispatchers.IO) {
            _showPrivateKey.emit(PreferenceUtil.getPrivateKey(application.applicationContext)!!)
        }
    }

    fun hidePrivateKey () {
        viewModelScope.launch {
            _showPrivateKey.emit(null)
        }
    }
}