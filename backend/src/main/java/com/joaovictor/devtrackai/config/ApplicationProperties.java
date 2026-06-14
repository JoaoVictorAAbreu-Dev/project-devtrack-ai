package com.joaovictor.devtrackai.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app")
public record ApplicationProperties(Security security) {
    public record Security(Jwt jwt) {
        public record Jwt(String secret, long expirationMinutes) {}
    }
}
