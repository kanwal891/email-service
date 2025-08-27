package com.example.emailservice.config;

import com.google.auth.oauth2.UserCredentials;
import com.google.auth.oauth2.AccessToken;
import jakarta.mail.Authenticator;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSenderImpl;

import java.io.IOException;
import java.util.Properties;

/**
 * Configuration class for setting up JavaMailSender with OAuth2 authentication.
 * 
 * <p>This class provides a Spring configuration for email sending capabilities using
 * OAuth2 authentication. All SMTP properties are configurable through external
 * properties files, making the implementation environment-agnostic.</p>
 * 
 * <p><b>Required Configuration Properties:</b></p>
 * <ul>
 *   <li><b>OAuth2 Credentials:</b>
 *     <ul>
 *       <li>{@code email.client-id}: OAuth2 client ID from your identity provider</li>
 *       <li>{@code email.client-secret}: OAuth2 client secret</li>
 *       <li>{@code email.refresh-token}: OAuth2 refresh token</li>
 *       <li>{@code email.from-email}: Email address used as sender</li>
 *     </ul>
 *   </li>
 *   <li><b>SMTP Configuration:</b>
 *     <ul>
 *       <li>{@code mail.smtp.host}: SMTP server hostname</li>
 *       <li>{@code mail.smtp.port}: SMTP server port</li>
 *       <li>{@code mail.smtp.auth}: Enable SMTP authentication (true/false)</li>
 *       <li>{@code mail.smtp.starttls.enable}: Enable STARTTLS (true/false)</li>
 *       <li>{@code mail.smtp.auth.mechanisms}: Authentication mechanisms</li>
 *       <li>{@code mail.smtp.connectiontimeout}: Connection timeout in milliseconds</li>
 *       <li>{@code mail.smtp.timeout}: Socket read timeout in milliseconds</li>
 *       <li>{@code mail.smtp.writetimeout}: Socket write timeout in milliseconds</li>
 *     </ul>
 *   </li>
 * </ul>
 * 
 * @see JavaMailSenderImpl
 * @see UserCredentials
 * @since 1.0
 * @version 2.0
 * @author [Your Name]
 */
@Configuration
public class OAuth2MailConfig {

    /**
     * OAuth2 client ID from the identity provider.
     */
    @Value("${email.client-id}")
    private String clientId;

    /**
     * OAuth2 client secret from the identity provider.
     */
    @Value("${email.client-secret}")
    private String clientSecret;

    /**
     * OAuth2 refresh token for obtaining access tokens.
     */
    @Value("${email.refresh-token}")
    private String refreshToken;

    /**
     * Email address that will be used as the sender.
     */
    @Value("${email.from-email}")
    private String userEmail;

    /**
     * SMTP server hostname. Defaults to Gmail's SMTP server if not specified.
     */
    @Value("${mail.smtp.host}")
    private String host;

    /**
     * SMTP server port. Defaults to 587 (submission port) if not specified.
     */
    @Value("${mail.smtp.port}")
    private int port;

    /**
     * Flag indicating whether SMTP authentication is required.
     * Defaults to true if not specified.
     */
    @Value("${mail.smtp.auth}")
    private boolean auth;

    /**
     * Flag indicating whether STARTTLS should be enabled.
     * Defaults to true if not specified.
     */
    @Value("${mail.smtp.starttls.enable}")
    private boolean starttls;

    /**
     * Authentication mechanisms to use. Defaults to XOAUTH2 if not specified.
     */
    @Value("${mail.smtp.auth.mechanisms}")
    private String authMechanisms;

    /**
     * Connection timeout in milliseconds. Defaults to 5000ms if not specified.
     */
    // @Value("${mail.smtp.connectiontimeout:5000}")
    private int connectionTimeout;

    /**
     * Socket read timeout in milliseconds. Defaults to 5000ms if not specified.
     */
    @Value("${mail.smtp.timeout}")
    private int timeout;

    /**
     * Socket write timeout in milliseconds. Defaults to 5000ms if not specified.
     */
    @Value("${mail.smtp.writetimeout}")
    private int writeTimeout;

    /**
     * Creates and configures a JavaMailSender instance with OAuth2 authentication.
     * 
     * <p>This method:
     * <ul>
     *   <li>Configures all SMTP properties from external configuration</li>
     *   <li>Sets up OAuth2 authentication using the provided credentials</li>
     *   <li>Configures timeouts for reliable operation</li>
     *   <li>Initializes a mail sender session with the specified properties</li>
     * </ul>
     * 
     * @return Fully configured JavaMailSender instance
     * @throws RuntimeException if there's an error during configuration or authentication setup
     * @see JavaMailSenderImpl
     * @see Session
     */
    @Bean
    public JavaMailSenderImpl javaMailSender() {
        Properties props = new Properties();
        props.put("mail.smtp.auth", String.valueOf(auth));
        props.put("mail.smtp.starttls.enable", String.valueOf(starttls));
        props.put("mail.smtp.auth.mechanisms", authMechanisms);
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", port);
        props.put("mail.smtp.connectiontimeout", connectionTimeout);
        props.put("mail.smtp.timeout", timeout);
        props.put("mail.smtp.writetimeout", writeTimeout);

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                try {
                    return new PasswordAuthentication(userEmail, getAccessToken());
                } catch (Exception e) {
                    throw new RuntimeException("Failed to get access token", e);
                }
            }
        });

        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
        mailSender.setSession(session);
        mailSender.setUsername(userEmail);

        return mailSender;
    }

    /**
     * Retrieves an OAuth2 access token using the configured credentials.
     * 
     * <p>This method:
     * <ul>
     *   <li>Creates UserCredentials from the configured client ID, secret, and refresh token</li>
     *   <li>Refreshes the token if expired</li>
     *   <li>Returns the access token value</li>
     * </ul>
     * 
     * @return Valid OAuth2 access token
     * @throws IOException if there's an error during token acquisition or if the token is invalid
     * @see UserCredentials
     * @see AccessToken
     */
    private String getAccessToken() throws IOException {
        UserCredentials credentials = UserCredentials.newBuilder()
                .setClientId(clientId)
                .setClientSecret(clientSecret)
                .setRefreshToken(refreshToken)
                .build();

        credentials.refreshIfExpired();
        AccessToken token = credentials.getAccessToken();

        if (token == null || token.getTokenValue() == null) {
            throw new IOException("Failed to obtain access token.");
        }

        return token.getTokenValue();
    }
}