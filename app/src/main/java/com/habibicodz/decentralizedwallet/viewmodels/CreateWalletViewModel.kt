package com.habibicodz.decentralizedwallet.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.habibicodz.decentralizedwallet.repositories.network.BitcoinRepository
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
            delay(500)
            _progressStatus.emit(WalletCreateStatus.Created)
            BitcoinRepository.getInstance().createNewWallet()
            delay(2000)
            _progressStatus.emit(null)
        }
    }

    fun cancelWalletCreation() {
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