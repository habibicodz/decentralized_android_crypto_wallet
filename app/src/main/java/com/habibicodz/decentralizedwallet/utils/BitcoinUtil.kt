package com.habibicodz.decentralizedwallet.utils

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.bouncycastle.jce.ECNamedCurveTable
import org.bouncycastle.jce.interfaces.ECPrivateKey
import org.bouncycastle.jce.interfaces.ECPublicKey
import org.bouncycastle.jce.spec.ECPrivateKeySpec
import java.math.BigInteger
import java.security.KeyPair

object BitcoinUtil {

    suspend fun derivePublicFromPrivate(privateKey: ByteArray, compressed: Boolean) =
        withContext(Dispatchers.IO) {
            val privateBigInteger = ECPrivateKeySpec(BigInteger(1, privateKey), ECNamedCurveTable.getParameterSpec("secp256k1"))
            val publicKey = privateBigInteger.params.g.multiply(privateBigInteger.d)
            publicKey.getEncoded(compressed)
        }


    suspend fun compressPublicKey(byteArray: ByteArray): ByteArray =
        withContext(Dispatchers.IO) {
            val firstByte = byteArray[0].toInt()
            if (isPubKeyCompressed(byteArray)) {
                when (firstByte) {
                    0x02, 0x03 -> {
                        return@withContext byteArray
                    }

                    else -> {
                        throw Exception("Invalid public key found")
                    }
                }
            }

            if (firstByte != 0x04 || byteArray.size != 65) throw Exception("Invalid public key")
            val ecParameterSpec = ECNamedCurveTable.getParameterSpec("secp256k1")
            val ecPoint = ecParameterSpec.curve.decodePoint(byteArray)

            ecPoint.getEncoded(true)
        }

    fun isPubKeyCompressed(byteArray: ByteArray) = byteArray.size == 32

    suspend fun generateBitcoinAddress(publicKey: ByteArray): String =
        withContext(Dispatchers.IO) {
            val compressedPubKey = compressPublicKey(publicKey)

            ""
        }



    fun KeyPair.derivePublicKey(compressed: Boolean): ByteArray {
        val publicKey = public as ECPublicKey
        return publicKey.q.getEncoded(compressed)
    }

    fun KeyPair.derivePrivateKey(): ByteArray {
        val privateKey = private as ECPrivateKey
        return privateKey.d.toByteArray()
    }
}