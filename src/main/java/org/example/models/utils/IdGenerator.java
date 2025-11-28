package org.example.models.utils;

import lombok.experimental.UtilityClass;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.Random;

@UtilityClass
public class IdGenerator {
    private final String eventPrefix = "E";
    private final Random random = new SecureRandom();
    private final int randomBound = 1000000; // Assuming lesser events would be hosted over a lifetime

    public static String generateEventId(){
        return generateId(eventPrefix);
    }

    private String generateId(final String prefix) {
        long timestamp = Instant.now().toEpochMilli();
        int randomNum = random.nextInt(randomBound); // 24-bit random number
        String randomHex = String.format("%06X", randomNum);
        return String.format("%s_%d_%s", prefix, timestamp, randomHex);
    }
}
