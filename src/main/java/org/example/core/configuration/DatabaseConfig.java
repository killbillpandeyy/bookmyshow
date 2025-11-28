package org.example.core.configuration;

import lombok.Data;

@Data
public class DatabaseConfig {
    private String url;
    private String username;
    private String password;
}
