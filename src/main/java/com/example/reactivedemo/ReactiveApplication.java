package com.example.reactivedemo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Integration test for Spring Boot application context
 * Verifies that the application starts successfully
 * 
 * @author Your Name
 * @version 1.0
 */
@SpringBootTest
@ActiveProfiles("test")
class ReactiveApplicationTests {

    /**
     * Test that the Spring application context loads successfully
     * This ensures all beans are properly configured
     */
    @Test
    void contextLoads() {
        // This test will fail if the context cannot be loaded
        // No explicit assertions needed - context loading is the test
    }
    
    /**
     * Test that the application starts successfully
     */
    @Test
    void applicationStarts() {
        // Verify application starts without errors
        // This is validated by the @SpringBootTest annotation
    }
}