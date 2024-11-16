package com.habibicodz.decentralizedwallet.encoding

import android.util.Log
import java.math.BigInteger

object EncodingUtil {
    object Base58 {
        private val BASE_58_ALPHABETS =
            "123456789ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz".toCharArray()

        fun encodeBytes(bytes: ByteArray): String {
            var value = BigInteger(1, bytes)
            val base58 = StringBuilder()

            Log.d("analyze", "Value: ${value.toByteArray().contentToString()}")
            while (value > BigInteger.ZERO) {
                //Containing Quotient and remainder
                val quotientAndReminder = value.divideAndRemainder(BigInteger.valueOf(58))
                base58.append(BASE_58_ALPHABETS[quotientAndReminder[1].toInt()])
                value = quotientAndReminder[0]

                Log.d(
                    "analyze",
                    "Quotient: ${
                        quotientAndReminder[0].toByteArray().contentToString()
                    } Remainder: ${quotientAndReminder[1].toByteArray().contentToString()}"
                )
                Log.d("analyze", "Value: ${value.toByteArray().contentToString()}")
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

        fun decodeString(str: String): ByteArray {
            return ByteArray(1)
        }
    }

    object Base64 {

    }
}