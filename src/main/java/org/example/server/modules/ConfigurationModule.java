package org.example.server.modules;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import org.example.core.configuration.AppConfiguration;

import java.io.File;
import java.io.IOException;

public class ConfigurationModule extends AbstractModule {
    private final String configPath;

    public ConfigurationModule(String configPath) {
        this.configPath = configPath;
    }

    @Override
    protected void configure() {

    }

    @Provides
    @Singleton
    public AppConfiguration provideAppConfiguration() {
        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());

        try {
            File configFile = new File(configPath);

            if (!configFile.exists()) {
                throw new IllegalStateException("Configuration file not found: " + configPath);
            }

            return mapper.readValue(configFile, AppConfiguration.class);

        } catch (IOException e) {
            throw new RuntimeException("Failed to load configuration from: " + configPath, e);
        }
    }
}
