package com.amdox.taskmanagement.config;

import java.util.HashMap;
import java.util.Map;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cloudinary.Cloudinary;

@Configuration
public class CloudinaryConfig {

    @Bean
    public Cloudinary cloudinary() {

        Map<String, String> config = new HashMap<>();

        config.put("cloud_name", "dn48ewejs");
        config.put("api_key", "765773986425867");
        config.put("api_secret", "vbKaRkifCymCYnNCPSfsZKjs4pg");

        return new Cloudinary(config);
    }
}