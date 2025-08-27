package com.example.emailservice.service;

import com.example.emailservice.dto.EmailRequest;
import com.example.emailservice.exception.EmailSendingException;

/**
 * Service interface for sending emails with different configurations.
 * 
 * <p>This interface defines the contract for email operations in the application,
 * providing methods for sending both simple emails and emails with attachments.
 * Implementations should handle the actual email transmission process.</p>
 *
 * <p><b>Usage Example:</b></p>
 * <pre>{@code
 * // Autowire the service
 * @Autowired
 * private EmailService emailService;
 *
 * // Create and send a simple email
 * EmailRequest simpleRequest = new EmailRequest();
 * // populate request fields...
 * emailService.sendSimpleMail(simpleRequest);
 *
 * // Create and send email with attachment
 * EmailRequest attachmentRequest = new EmailRequest();
 * // populate request fields including attachment...
 * emailService.sendMailWithAttachment(attachmentRequest);
 * }</pre>
 *
 * @see EmailRequest
 * @since 1.0
 */
public interface EmailService {

    /**
     * Sends a simple email message without attachments.
     *
     * <p>The implementation should handle the complete email sending process including:
     * <ul>
     *   <li>Recipient validation</li>
     *   <li>Message construction</li>
     *   <li>Actual transmission</li>
     *   <li>Error handling</li>
     * </ul>
     *
     * @param request the email request containing all necessary details including:
     *                <ul>
     *                  <li>Recipient address(es)</li>
     *                  <li>Email subject</li>
     *                  <li>Email body content</li>
     *                  <li>Optional CC/BCC recipients</li>
     *                </ul>
     * @throws IllegalArgumentException if the request is null or contains invalid data
     * @throws EmailSendingException if an error occurs during email transmission
     */
    void sendSimpleMail(EmailRequest request) throws EmailSendingException;

    /**
     * Sends an email message with one or more attachments.
     *
     * <p>In addition to standard email functionality, implementations must:
     * <ul>
     *   <li>Validate attachment presence and content</li>
     *   <li>Handle attachment encoding</li>
     *   <li>Manage attachment size limitations</li>
     * </ul>
     *
     * @param request the email request containing all content and attachments including:
     *                <ul>
     *                  <li>All fields required for simple emails</li>
     *                  <li>Non-null, non-empty file attachment</li>
     *                </ul>
     * @throws IllegalArgumentException if the request is null, has no attachment,
     *         or contains invalid data
     * @throws EmailSendingException if an error occurs during email transmission
     *         or attachment processing
     */
    void sendMailWithAttachment(EmailRequest request) throws EmailSendingException;
}