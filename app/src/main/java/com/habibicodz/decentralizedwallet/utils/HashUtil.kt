package com.habibicodz.decentralizedwallet.utils

import android.os.Message
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.bouncycastle.jce.provider.BouncyCastleProvider
import java.security.MessageDigest

object HashUtil {
    const val algoSha256 = "SHA256"
    const val algoRipeMD160 = "RIPEMD160"

    suspend fun hashMessage(bytes: ByteArray, algo: String): ByteArray =
        withContext(Dispatchers.IO) {
            val messageDigest = MessageDigest.getInstance(algo, BouncyCastleProvider())
            messageDigest.digest(bytes)
        }
}