package org.example.core.managed;

import com.aerospike.client.AerospikeClient;
import io.dropwizard.lifecycle.Managed;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class AerospikeClientManager implements Managed {

    private final AerospikeClient client;

    public AerospikeClientManager(AerospikeClient client) {
        this.client = client;
    }

    @Override
    public void start() {
        log.info("Aerospike client started");
    }

    @Override
    public void stop() {
        if (client != null && client.isConnected()) {
            log.info("Closing Aerospike client");
            client.close();
        }
    }
}