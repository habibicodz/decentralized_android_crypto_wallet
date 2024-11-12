package com.habibicodz.decentralizedwallet.utils

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.security.SecureRandom

object EntropyUtil {
    suspend fun getRandomEntropy(numBytes: Int): ByteArray {
        val byteArray: ByteArray = ByteArray(numBytes)
        withContext(Dispatchers.IO) {
            val secureRandom = SecureRandom()
            secureRandom.nextBytes(byteArray)
        }

        return byteArray;
    }
}