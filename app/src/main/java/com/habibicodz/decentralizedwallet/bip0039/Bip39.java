package com.habibicodz.decentralizedwallet.bip0039;

import android.util.Log;

import com.habibicodz.decentralizedwallet.bip0039.words.English;
import com.habibicodz.decentralizedwallet.utils.HashUtil;

import java.util.Arrays;


public class Bip39 {
    public static final int _12_WORD_ENT = 128 / 8;
    public static final int _24_WORD_ENT = 256 / 8;

    public static String[] generateRecoveryPhrase(final byte[] ent) {
        final StringBuilder stringBuilder = new StringBuilder();
        final int checksum = getChecksum(ent);

        for (byte byt: ent) {
            final String binaryString = String.format("%8s", Integer.toBinaryString(Byte.toUnsignedInt(byt))).replace(' ', '0');
            stringBuilder.append(binaryString);
        }
        stringBuilder.append(String.format("%4s", Integer.toBinaryString(checksum)).replace(' ', '0'));
        final String binaryString = stringBuilder.toString();
        final int wordsLength = binaryString.length() / 11;
        final int chunkLength = 11;
        final String[] wordList = new String[wordsLength];
        for (int i = 0; i <= binaryString.length() / wordsLength; i++) {
            final int startIndex = i * chunkLength;
            final int endIndex = startIndex + chunkLength;
            final String splitStr = binaryString.substring(startIndex, endIndex);
            final int wordListIndex = Integer.parseUnsignedInt(splitStr, 2);
            wordList[i] = English.WORDS[wordListIndex];
        }
        return wordList;
    }

    private static int getChecksum(final byte[] ent) {
        final byte[] sha256Hashed = HashUtil.hashMessage(ent, HashUtil.ALGO_SHA_256);
        final byte firstByte = sha256Hashed[0];
        return Byte.toUnsignedInt(firstByte) >> 4;
    }
}