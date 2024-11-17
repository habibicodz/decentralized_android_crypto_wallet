package com.habibicodz.decentralizedwallet.viewmodels

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.habibicodz.decentralizedwallet.repositories.network.BitcoinRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.delayEach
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
            val startTime = System.currentTimeMillis()
            BitcoinRepository.getInstance().createNewWallet()
            val end = System.currentTimeMillis() - startTime
            Log.d("analyze", "End: $end")
            _progressStatus.emit(WalletCreateStatus.Created)
            delay(500)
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