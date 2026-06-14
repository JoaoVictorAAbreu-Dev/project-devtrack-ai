package com.joaovictor.devtrackai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import com.joaovictor.devtrackai.config.ApplicationProperties;

@SpringBootApplication
@EnableConfigurationProperties(ApplicationProperties.class)
public class DevTrackAiApplication {
    public static void main(String[] args) {
        SpringApplication.run(DevTrackAiApplication.class, args);
    }
}
