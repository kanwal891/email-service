package com.example.emailservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class EmailServiceApplicationTest {

    /**
     * Tests that the application context loads successfully.
     * @param context the automatically injected application context
     */
    @Test
    void contextLoads(ApplicationContext context) {
        assertNotNull(context, "Application context should not be null");
    }

    /**
     * Tests that the main method can be invoked without exceptions.
     * Uses a system property to avoid port conflicts during testing.
     */
    @Test
    void mainMethodStartsApplication() {
        // Set a random port to avoid conflicts
        System.setProperty("server.port", "8081");
        
        assertDoesNotThrow(() -> EmailServiceApplication.main(new String[] {}),
            "Application main method should start without exceptions");
    }
}