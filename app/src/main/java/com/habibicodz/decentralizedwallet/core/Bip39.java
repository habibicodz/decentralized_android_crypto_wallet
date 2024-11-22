package com.habibicodz.decentralizedwallet.core;

import com.habibicodz.decentralizedwallet.utils.EntropyUtil;
import com.habibicodz.decentralizedwallet.utils.HashUtil;


public class Bip39 {
    public static final int _12_WORD_ENT = 128 / 8;
    public static final int _24_WORD_ENT = 256 / 8;

    public static void generateRecoveryPhrase() {
        final StringBuilder stringBuilder = new StringBuilder();
        final byte[] ent = EntropyUtil.INSTANCE.getRandomEntropy(_12_WORD_ENT);
        final int checksum = getChecksum(ent);

        for (byte byt: ent) {
            final String binaryString = String.format("%8s", Integer.toBinaryString(Byte.toUnsignedInt(byt))).replace(' ', '0');
            stringBuilder.append(binaryString);
        }

        stringBuilder.append(Integer.toBinaryString(checksum));
        final String binaryString = stringBuilder.toString();
        final int wordsLength = binaryString.length() / 11;
        final int chunkLength = 11;


        for (int i = 0; i <= binaryString.length() / wordsLength; i++) {
            final int startIndex = i * chunkLength;
            final int endIndex = startIndex + chunkLength;

            final int binary = Integer.parseUnsignedInt(binaryString.substring(startIndex, endIndex - 1), 2);
        }
    }

    private static int getChecksum(final byte[] ent) {
        final byte[] sha256Hashed = HashUtil.hashMessage(ent, HashUtil.ALGO_SHA_256);
        final byte firstByte = sha256Hashed[0];
        return Byte.toUnsignedInt(firstByte) >> 4;
    }
}