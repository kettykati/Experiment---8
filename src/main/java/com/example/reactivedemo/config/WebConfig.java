package com.example.reactivedemo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.config.CorsRegistry;
import org.springframework.web.reactive.config.EnableWebFlux;
import org.springframework.web.reactive.config.WebFluxConfigurer;

/**
 * Web configuration for Spring WebFlux
 * Configures CORS, interceptors, and other web-related settings
 * 
 * @author Your Name
 * @version 1.0
 */
@Configuration
@EnableWebFlux
public class WebConfig implements WebFluxConfigurer {

    /**
     * Configure CORS (Cross-Origin Resource Sharing)
     * Allows requests from any origin for development
     * For production, specify exact origins
     * 
     * @param registry CORS registry
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("*")  // In production, specify: "http://example.com"
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS", "HEAD")
                .allowedHeaders("*")
                .exposedHeaders("Authorization", "Content-Type")
                .maxAge(3600);  // Cache preflight response for 1 hour
    }
}