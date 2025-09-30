package org.test;

import java.security.SecureRandom;
import java.util.Base64;

public class KeyGen {
    /**
     * Generates random key of specified size. The key is converted to Base64.
     * @param keyLen {@code int} byte size of key. 32-byte key is recommended.
     * @return {@link String} randomly generated key.
     */
    public static String generateKey(int keyLen){
        if(keyLen <= 0) throw new IllegalArgumentException("Key length must be greater than 0.");
        SecureRandom rng = new SecureRandom();
        byte[] random = new byte[keyLen];

        rng.nextBytes(random);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(random);
    }
}