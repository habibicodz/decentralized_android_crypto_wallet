package com.habibicodz.decentralizedwallet.repositories.network

import android.util.Log
import com.habibicodz.decentralizedwallet.encoding.EncodingUtil
import com.habibicodz.decentralizedwallet.utils.BitcoinUtil
import com.habibicodz.decentralizedwallet.utils.EntropyUtil
import com.habibicodz.decentralizedwallet.utils.HashUtil
import org.bouncycastle.crypto.digests.EncodableDigest

class BitcoinRepository {
    object NetworkByte {
        const val MAIN_NET = 0x00
        const val TEST_NET = 0x00
    }

    suspend fun createNewWallet() {
        val networkByte = NetworkByte.MAIN_NET
        val privateKey = EntropyUtil.getRandomEntropy(32)
        val mainNetAddress = getMainNetAddressFromPrivateKey(privateKey)
        val base58Encode = EncodingUtil.Base58.encodeBytes(mainNetAddress)
        Log.d("analyze", "Final MainNet Address: $base58Encode")
    }

    suspend fun getMainNetAddressFromPrivateKey(privateKey: ByteArray): ByteArray {
        if (privateKey.size != 32) throw Exception("Invalid private key")
        val networkByte = NetworkByte.MAIN_NET

        //Derived public key
        val publicKey = BitcoinUtil.derivePublicFromPrivate(privateKey, true)

        //SHA256 hashed of the public key
        val sha256Hashed = HashUtil.hashMessage(publicKey, HashUtil.algoSha256)

        //RIPEMD160 hashed of the SHA256 hashed bytes (This is also called PKH or public key hash)
        val publicKeyHash = HashUtil.hashMessage(sha256Hashed, HashUtil.algoRipeMD160)

        //Prefixed the RIPEMD160 with network byte (This is also called Extended Public key hash or xPkh)
        val xPublicKeyHash = ByteArray(publicKeyHash.size + 1)
        xPublicKeyHash[0] = networkByte.toByte()
        for (i in publicKeyHash.indices) {
            xPublicKeyHash[i + 1] = publicKeyHash[i]
        }

        //Double hash the extended public key hash with sha256
        val doubleSha256Hash = HashUtil.hashMessage(
            HashUtil.hashMessage(xPublicKeyHash, HashUtil.algoSha256),
            HashUtil.algoSha256
        )

        //Checksum of doubleSha256Hash (first four bytes)
        val checksum = doubleSha256Hash.copyOfRange(0, 4)

        //Final bitcoin address in
        val bitcoinAddressInBytes = xPublicKeyHash.copyOf(xPublicKeyHash.size + checksum.size)
        for (i in checksum.indices) {
            bitcoinAddressInBytes[xPublicKeyHash.size + i] = checksum[i]
        }

        return bitcoinAddressInBytes
    }

    companion object {
        private var INSTANCE: BitcoinRepository? = null
        fun getInstance(): BitcoinRepository {
            synchronized(this) {
                if (INSTANCE == null) {
                    INSTANCE = BitcoinRepository()
                }

                return INSTANCE!!
            }
        }
    }
}