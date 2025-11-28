package org.example.core.configuration;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class AerospikeLockConfiguration {
    @JsonProperty
    private String host = "localhost";

    @JsonProperty
    private int port = 3000;

    @JsonProperty
    private String namespace = "test";

    @JsonProperty("lockTtlSeconds")
    private int lockTtlSeconds = 60;

    @JsonProperty("lockBinName")
    private String lockBinName = "locked_by";

    @JsonProperty("lockSetName")
    private String lockSetName = "locks";

    @JsonProperty
    private int timeout = 1000;

    @JsonProperty
    private int maxConnsPerNode = 300;
}
