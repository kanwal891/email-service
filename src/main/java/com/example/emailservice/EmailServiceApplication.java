package com.example.emailservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Email Service application.
 * 
 * <p>This class serves as the configuration and bootstrap class for the Spring Boot application.
 * It enables auto-configuration and component scanning for the email service components.</p>
 * 
 * <p>The application provides RESTful endpoints for sending emails with various configurations,
 * including simple text emails and emails with attachments. It handles email transmission
 * through configured SMTP servers with support for OAuth2 authentication.</p>
 * 
 * <p><b>Key Features:</b></p>
 * <ul>
 *   <li>Auto-configuration of Spring Boot and dependent components</li>
 *   <li>Embedded web server support (Tomcat by default)</li>
 *   <li>Component scanning for the {@code com.example.emailservice} package and sub-packages</li>
 *   <li>Externalized configuration support through application.properties/yml</li>
 * </ul>
 * 
 * <p><b>Usage:</b></p>
 * <pre>{@code
 * // Build the application (usually via Maven/Gradle)
 * mvn clean package
 * 
 * // Run the application
 * java -jar target/email-service.jar
 * 
 * // Or run directly from IDE by executing main() method
 * }</pre>
 * 
 * @see org.springframework.boot.autoconfigure.SpringBootApplication
 * @since 1.0.0
 * @version 1.0.0
 */
@SpringBootApplication
public class EmailServiceApplication {

    /**
     * Main method that serves as the entry point for the application.
     * 
     * <p>Delegates to Spring Boot's {@link SpringApplication} to bootstrap the application
     * context and start the embedded web server.</p>
     * 
     * @param args command line arguments passed to the application. These can include:
     *             <ul>
     *               <li>Spring profile configurations (--spring.profiles.active=prod)</li>
     *               <li>Server port configuration (--server.port=8081)</li>
     *               <li>Other Spring Boot configuration properties</li>
     *             </ul>
     */
    public static void main(String[] args) {
        SpringApplication.run(EmailServiceApplication.class, args);
    }
}