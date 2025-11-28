package org.example.core.locking;

import com.aerospike.client.AerospikeClient;
import com.aerospike.client.Bin;
import com.aerospike.client.Key;
import com.aerospike.client.Record;
import com.aerospike.client.policy.Policy;
import com.aerospike.client.policy.RecordExistsAction;
import com.aerospike.client.policy.WritePolicy;
import com.google.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import org.example.core.configuration.AerospikeLockConfiguration;

@Slf4j
public class AerospikeLockingService implements LockingService{
    @Inject
    private final AerospikeClient client;
    private final AerospikeLockConfiguration lockConfiguration;

    private final String NAMESPACE;
    private final String LOCK_BIN_NAME;
    private final int LOCK_TTL;
    private final String LOCK_SET;

    @Inject
    public AerospikeLockingService(AerospikeClient client, AerospikeLockConfiguration lockConfiguration) {
        this.client = client;
        this.lockConfiguration = lockConfiguration;
        this.NAMESPACE = lockConfiguration.getNamespace();
        this.LOCK_BIN_NAME = lockConfiguration.getLockBinName();
        this.LOCK_TTL = lockConfiguration.getLockTtlSeconds();
        this.LOCK_SET = lockConfiguration.getLockSetName();
    }

    public boolean acquireLock(String eventId, String seatNumber, String userId) {
        final String lockKeyString = buildLockKeyString(eventId, seatNumber);
        final Key key = new Key(NAMESPACE, LOCK_SET, lockKeyString);

        WritePolicy policy = new WritePolicy();
        policy.sendKey = true;
        policy.expiration = this.LOCK_TTL;
        policy.recordExistsAction = RecordExistsAction.CREATE_ONLY;

        try {
            client.put(policy, key, new Bin(LOCK_BIN_NAME,userId));
            log.info("Acquired lock for seat: {} by {}", lockKeyString, userId);
            return true;

        } catch (Exception e) {
            log.debug("Failed to acquire lock for seat: {}. It is likely already locked.", lockKeyString);
            return false;
        }
    }

    public boolean releaseLock(String eventId, String seatNumber) {
        final String lockKeyString = buildLockKeyString(eventId, seatNumber);
        final Key key = new Key(NAMESPACE, LOCK_SET, lockKeyString);
        try {
            boolean deleted = client.delete(new WritePolicy(), key);
            if (deleted) {
                log.info("Successfully released lock for seat: {}", lockKeyString);
            } else {
                log.warn("Lock not found or already expired/released for seat: {}", lockKeyString);
            }
            return deleted;
        } catch (Exception e) {
            log.error("Error releasing lock for seat: {}", lockKeyString, e);
            return false;
        }
    }

    public boolean isLocked(String eventId, String seatNumber){
        final String lockKeyString = buildLockKeyString(eventId, seatNumber);
        final Key key = new Key(NAMESPACE, LOCK_SET, lockKeyString);

        Record record = client.get(new Policy(), key);
        return record != null;
    }

    public boolean updateLockTtl(String eventId, String seatNumber, int newTtlSeconds) {
        final String lockKeyString = buildLockKeyString(eventId, seatNumber);
        final Key key = new Key(NAMESPACE, LOCK_SET, lockKeyString);
        WritePolicy policy = new WritePolicy();
        policy.expiration = newTtlSeconds;
        policy.recordExistsAction = RecordExistsAction.UPDATE_ONLY;

        try {
            client.touch(policy, key);
            log.info("Successfully updated TTL for lock {} to {} seconds.", lockKeyString, newTtlSeconds);
            return true;
        } catch (Exception e) {
            log.warn("Failed to update TTL for lock {}. Lock may have expired: {}", lockKeyString, e.getMessage());
            return false;
        }
    }

    private String buildLockKeyString(String eventId, String seatNumber) {
        return eventId + "::" + seatNumber;
    }
}
