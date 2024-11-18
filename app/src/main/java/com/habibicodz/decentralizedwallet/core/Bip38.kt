package com.habibicodz.decentralizedwallet.core

import android.util.Log
import com.habibicodz.decentralizedwallet.utils.EntropyUtil
import com.habibicodz.decentralizedwallet.utils.HashUtil
import java.io.ByteArrayOutputStream

object Bip39 {
    object WordLengthEntropy {
        const val _12_WORD_ENT = 128 / 8;
        const val _24_WORD_ENT = 256 / 8;
    }

    suspend fun generateRecoveryPhrase(): String {
        val entropy = EntropyUtil.getRandomEntropy(WordLengthEntropy._12_WORD_ENT)
        val sha256Hashed = HashUtil.hashMessage(entropy, HashUtil.algoSha256)
        val firstByte = sha256Hashed[0]
        val checksum = firstByte.toInt() shr 4

        val byteArrayOutputString = ByteArrayOutputStream()
        byteArrayOutputString.write(entropy)
        byteArrayOutputString.write(checksum)
        val finalBytes = byteArrayOutputString.toByteArray()

        println("Final bytes: ${finalBytes.contentToString()} Length: ${finalBytes.size}")

        byteArrayOutputString.flush()
        byteArrayOutputString.close()
        return ""
    }
}