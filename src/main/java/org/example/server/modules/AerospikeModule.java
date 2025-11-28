package org.example.server.modules;

import com.aerospike.client.AerospikeClient;
import com.aerospike.client.policy.ClientPolicy;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import lombok.extern.slf4j.Slf4j;
import org.example.core.configuration.AerospikeConfiguration;
import org.example.core.configuration.AerospikeLockConfiguration;

@Slf4j
public class AerospikeModule extends AbstractModule {

    private final AerospikeConfiguration aerospikeConfig;

    public AerospikeModule(AerospikeConfiguration aerospikeConfig) {
        this.aerospikeConfig = aerospikeConfig;
    }

    @Override
    protected void configure() {
    }

    @Provides
    @Singleton
    public AerospikeConfiguration provideAerospikeConfiguration(){
        return aerospikeConfig;
    }

    @Provides
    @Singleton
    public AerospikeLockConfiguration provideAerospikeLockConfiguration(){
        return aerospikeConfig.getLockConfiguration();
    }


    @Provides
    @Singleton
    public AerospikeClient provideAerospikeClient() {
        try {
            log.info("Initializing Aerospike client connecting to {}:{}",
                    aerospikeConfig.getHost(), aerospikeConfig.getPort());

            ClientPolicy policy = new ClientPolicy();
            policy.timeout = aerospikeConfig.getTimeout();
            policy.maxConnsPerNode = aerospikeConfig.getMaxConnsPerNode();
            policy.connPoolsPerNode = aerospikeConfig.getConnPoolsPerNode();

            AerospikeClient client = new AerospikeClient(
                    policy,
                    aerospikeConfig.getHost(),
                    aerospikeConfig.getPort()
            );

            log.info("Aerospike client initialized successfully");
            return client;

        } catch (Exception e) {
            log.error("Failed to initialize Aerospike client", e);
            throw new RuntimeException("Could not initialize Aerospike client", e);
        }
    }
}
