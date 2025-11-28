package org.example.core.dedupe;

import com.google.inject.Singleton;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Singleton
public class DedupeChecker {
    private final ConcurrentMap<String, Boolean> seenItems;

    public DedupeChecker() {
        this.seenItems = new ConcurrentHashMap<>();
    }

    public boolean isDuplicateAndRecord(String item) {
        boolean isDuplicate = seenItems.containsKey(item);
        if (!isDuplicate) {
            seenItems.put(item, Boolean.TRUE);
        }
        return isDuplicate;
    }

}
