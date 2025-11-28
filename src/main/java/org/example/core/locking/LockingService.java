package org.example.core.locking;

public interface LockingService {
    boolean acquireLock(String eventId, String seatNumber, String userId);

    boolean releaseLock(String eventId, String seatNumber);

    boolean isLocked(String eventId, String seatNumber);

    boolean updateLockTtl(String eventId, String seatNumber, int newTtlSeconds);
}
