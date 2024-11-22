package com.habibicodz.decentralizedwallet.utils

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.security.SecureRandom

object EntropyUtil {
    fun getRandomEntropy(numBytes: Int): ByteArray {
        val byteArray: ByteArray = ByteArray(numBytes)
        val secureRandom = SecureRandom()
        secureRandom.nextBytes(byteArray)
        return byteArray;
    }
}