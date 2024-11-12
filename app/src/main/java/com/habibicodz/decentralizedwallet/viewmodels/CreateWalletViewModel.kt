package com.habibicodz.decentralizedwallet.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.habibicodz.decentralizedwallet.utils.BitcoinUtil
import com.habibicodz.decentralizedwallet.utils.KeyUtil
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CreateWalletViewModel(
    private val application: Application
): AndroidViewModel(application) {
    private val _progressStatus = MutableStateFlow<WalletCreateStatus?>(null)
    val progressStatus = _progressStatus.asStateFlow()

    fun askWalletCreate() {
        viewModelScope.launch {
            _progressStatus.emit(WalletCreateStatus.Asking)
        }
    }

    fun  startWalletCreation() {
        viewModelScope.launch {
            _progressStatus.emit(WalletCreateStatus.Creating)
            delay(2000)
            _progressStatus.emit(WalletCreateStatus.Created)
            KeyUtil.generateKeyPair()
            delay(2000)
            _progressStatus.emit(null)
        }
    }

    fun stopWalletCreation() {
        viewModelScope.launch {
            _progressStatus.emit(null)
        }
    }
}


sealed class WalletCreateStatus {
    data object Asking: WalletCreateStatus()
    data object Creating: WalletCreateStatus()
    data object Created: WalletCreateStatus()
}