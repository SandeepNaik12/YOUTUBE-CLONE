package com.sandy.configuration;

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
	        config.put("cloud_name", "dgujijukf");
	        config.put("api_key", "515243284789513");
	        config.put("api_secret", "pWKYQMS5OnUSkUqiCY5zVraCmAw");
	        return new Cloudinary(config);
	    }
	}

