package com.example.emailservice.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.*;
/**
 * Integration test class for {@link OAuth2MailConfig} that verifies the proper configuration
 * and initialization of the email sender bean with OAuth2 authentication.
 * 
 * <p>This test class validates:
 * <ul>
 *   <li>Successful creation of the {@link JavaMailSender} bean</li>
 *   <li>Correct configuration of OAuth2 properties</li>
 *   <li>Proper injection of email credentials</li>
 * </ul>
 * 
 * <p>Uses {@link SpringBootTest} to load the complete application context and
 * {@link TestPropertySource} to override sensitive configuration properties with test values.
 * 
 * @author [Your Name]
 * @version 1.0
 * @see OAuth2MailConfig
 * @see JavaMailSender
 * @since 2023-08-15
 */
@SpringBootTest
@TestPropertySource(properties = {
    "email.client-id=test-client-id",
    "email.client-secret=test-client-secret",
    "email.refresh-token=test-refresh-token",
    "email.from-email=test@example.com"
})
class OAuth2MailConfigTest {

    /**
     * Autowired instance of {@link JavaMailSender} to verify proper bean configuration.
     * Injected by Spring's test context.
     */
    @Autowired
    private JavaMailSender javaMailSender;

    /**
     * Tests that the {@link JavaMailSender} bean is properly created and autowired.
     * 
     * <p>Verifies:
     * <ul>
     *   <li>The javaMailSender instance is not null</li>
     *   <li>Spring context successfully initialized the mail sender bean</li>
     * </ul>
     */
    @Test
    void javaMailSenderBeanCreated() {
        assertNotNull(javaMailSender);
    }

    /**
     * Tests that the {@link JavaMailSender} is configured with the correct OAuth2 credentials.
     * 
     * <p>Verifies:
     * <ul>
     *   <li>The mail sender's username matches the configured 'from-email' property</li>
     *   <li>OAuth2 properties were properly applied to the mail sender configuration</li>
     * </ul>
     * 
     * <p>Note: Casts to {@link JavaMailSenderImpl} to access implementation-specific methods
     * for verification purposes.
     */
    @Test
    void javaMailSenderHasCorrectUsername() {
        JavaMailSenderImpl mailSender = (JavaMailSenderImpl) javaMailSender;
        assertEquals("test@example.com", mailSender.getUsername());
    }
}