package com.habibicodz.decentralizedwallet.viewmodels

import android.app.Application
import android.text.style.TabStopSpan.Standard
import android.util.Log
import androidx.compose.ui.platform.LocalGraphicsContext
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.habibicodz.decentralizedwallet.bip0039.Bip39
import com.habibicodz.decentralizedwallet.encoding.EncodingUtil
import com.habibicodz.decentralizedwallet.utils.EntropyUtil
import com.habibicodz.decentralizedwallet.utils.PreferenceUtil
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import org.bouncycastle.util.encoders.Hex
import java.nio.charset.StandardCharsets

class CreateWalletViewModel(
    private val application: Application
): AndroidViewModel(application) {
    private val _progressStatus = MutableStateFlow<WalletCreateStatus?>(null)
    val progressStatus = _progressStatus.asStateFlow()

    private val _channel = Channel<UiEvent>()
    val channel = _channel.receiveAsFlow()

    fun askWalletCreate() {
        viewModelScope.launch {
            _progressStatus.emit(WalletCreateStatus.Asking)
        }
    }

    fun  startWalletCreation() {
        viewModelScope.launch {
            _progressStatus.emit(WalletCreateStatus.Creating)
            delay(500)

            val privateKey = EntropyUtil.getRandomEntropy(32)
            val privateKeyHex = EncodingUtil.Hex.encode(privateKey)
            PreferenceUtil.savePrivateKey(application.applicationContext, privateKeyHex)
            _progressStatus.emit(WalletCreateStatus.Created)
            delay(500)
            _progressStatus.emit(null)
            _channel.send(UiEvent.WalletCreated)
        }
    }

    fun cancelWalletCreation() {
        viewModelScope.launch {
            _progressStatus.emit(null)
        }
    }

    fun generateBip39Wallet() {
        viewModelScope.launch {
            val entropy = EntropyUtil.getRandomEntropy(Bip39._12_WORD_ENT)
            Log.d("analyze", "Entropy: ${String(Hex.encode(entropy), StandardCharsets.UTF_8)}");
            val mnemonicPhrase = Bip39.generateRecoveryPhrase(entropy)
            Log.d("analyze", "Recovery Phrase: ${mnemonicPhrase.contentToString()}");
        }
    }
}

sealed class UiEvent {
    data object WalletCreated: UiEvent()
}

sealed class WalletCreateStatus {
    data object Asking: WalletCreateStatus()
    data object Creating: WalletCreateStatus()
    data object Created: WalletCreateStatus()
}