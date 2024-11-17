package com.habibicodz.decentralizedwallet.encoding

import org.bouncycastle.util.encoders.Hex
import java.math.BigInteger
import java.nio.charset.StandardCharsets

object EncodingUtil {
    object Base58 {
        private val BASE_58_ALPHABETS =
            "123456789ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz".toCharArray()

        fun encodeBytes(bytes: ByteArray): String {
            var value = BigInteger(1, bytes)
            val base58 = StringBuilder()
            while (value > BigInteger.ZERO) {
                //Containing Quotient and remainder
                val quotientAndReminder = value.divideAndRemainder(BigInteger.valueOf(58))
                base58.append(BASE_58_ALPHABETS[quotientAndReminder[1].toInt()])
                value = quotientAndReminder[0]
            }

            //Append 1 for each leading zero 0x00 from the input (bytes)
            for (byte in bytes) {
                if (byte.toInt() == 0x00) {
                    base58.append(BASE_58_ALPHABETS[0])
                } else {
                    break
                }
            }

            return base58.reverse().toString()
        }
    }

    object Hex {
        fun encode (bytes: ByteArray): String = String(org.bouncycastle.util.encoders.Hex.encode(bytes), StandardCharsets.UTF_8)
        fun decode (hex: String): ByteArray {
            val byteArray = hex.toByteArray(StandardCharsets.UTF_8)
            return org.bouncycastle.util.encoders.Hex.decode(byteArray)
        }
    }
}