package org.example.core.configuration;

import lombok.Data;

@Data
public class AerospikeConfiguration {

    private String host;
    private int port;
    private int timeout;
    private int maxConnsPerNode;
    private int connPoolsPerNode;
    private AerospikeLockConfiguration lockConfiguration;

    public static AerospikeConfiguration defaultConfig() {
        AerospikeConfiguration config = new AerospikeConfiguration();
        config.setHost("localhost");
        config.setPort(3000);
        config.setTimeout(1000);
        config.setMaxConnsPerNode(300);
        config.setConnPoolsPerNode(1);

        AerospikeLockConfiguration lockConfig = new AerospikeLockConfiguration();
        lockConfig.setNamespace("test");
        lockConfig.setLockSetName("seat_locks");
        lockConfig.setLockBinName("lock_owner");
        lockConfig.setLockTtlSeconds(300); // 5 minutes

        config.setLockConfiguration(lockConfig);
        return config;
    }
}
