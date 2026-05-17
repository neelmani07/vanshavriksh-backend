package com.vanshavriksh.backend;

import com.vanshavriksh.backend.config.JwtProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableConfigurationProperties(JwtProperties.class)
@EnableCaching
public class VanshavrikshApplication {

    public static void main(String[] args) {
        SpringApplication.run(VanshavrikshApplication.class, args);
    }
}
