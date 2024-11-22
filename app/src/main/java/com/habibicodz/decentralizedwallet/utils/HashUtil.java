package com.habibicodz.decentralizedwallet.utils;

import org.bouncycastle.jce.provider.BouncyCastleProvider;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;


public class HashUtil {
    public static final String ALGO_SHA_256 = "SHA-256";
    public static final String ALGO_RIPE_MD160 = "RIPEMD160";

    public static byte[] hashMessage(final byte[] bytes, final String algo) {
        try {
            final MessageDigest messageDigest = MessageDigest.getInstance(algo, new BouncyCastleProvider());
            return messageDigest.digest(bytes);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}