package com.example.emailservice.service.impl;

import com.example.emailservice.client.EmailClient;
import com.example.emailservice.dto.EmailRequest;
import com.example.emailservice.exception.EmailSendingException;
import com.example.emailservice.service.EmailService;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Default implementation of the {@link EmailService} interface that provides
 * business logic for email operations.
 * 
 * <p>This service implementation handles:
 * <ul>
 *   <li>Validation of email requests and attachments</li>
 *   <li>Delegation to the email client for actual sending operations</li>
 *   <li>Proper exception handling and translation</li>
 *   <li>Email address format validation</li>
 * </ul>
 * 
 * <p><b>Key Responsibilities:</b></p>
 * <ul>
 *   <li>Ensuring all required fields are present and valid before sending emails</li>
 *   <li>Validating attachment properties (presence, content, filename)</li>
 *   <li>Converting service layer exceptions to appropriate domain exceptions</li>
 *   <li>Providing utility methods for email list processing</li>
 * </ul>
 * 
 * @see EmailService
 * @see EmailClient
 * @see EmailRequest
 * @since 1.0
 * @version 1.1
 */
@Service
public class EmailServiceImpl implements EmailService {

    private final EmailClient emailClient;

    /**
     * Constructs a new EmailServiceImpl with the specified EmailClient.
     * 
     * @param emailClient the email client implementation used for sending emails.
     *                    Must not be {@code null}.
     * @throws IllegalArgumentException if emailClient is null
     */
    public EmailServiceImpl(EmailClient emailClient) {
        Assert.notNull(emailClient, "EmailClient cannot be null");
        this.emailClient = emailClient;
    }

    /**
     * {@inheritDoc}
     * 
     * <p>Sends a simple email without attachments after validating the request.</p>
     * 
     * <p><b>Validation includes:</b></p>
     * <ul>
     *   <li>Non-null request</li>
     *   <li>Non-empty recipient list</li>
     *   <li>Valid email addresses</li>
     *   <li>Non-empty subject and body</li>
     * </ul>
     * 
     * @param request the email request containing all necessary details
     * @throws IllegalArgumentException if the request is invalid
     * @throws EmailSendingException if an error occurs while sending the email
     */
    @Override
    public void sendSimpleMail(EmailRequest request) throws EmailSendingException {
        validateEmailRequest(request);
        try {
            emailClient.sendSimpleMessage(request);
        } catch (Exception e) {
            throw new EmailSendingException("Failed to send simple email", e);
        }
    }

    /**
     * {@inheritDoc}
     * 
     * <p>Sends an email with attachment after validating both the request and attachment.</p>
     * 
     * <p><b>Additional validation includes:</b></p>
     * <ul>
     *   <li>Non-null attachment</li>
     *   <li>Non-empty attachment content</li>
     *   <li>Valid attachment filename</li>
     * </ul>
     * 
     * @param request the email request containing content and attachment
     * @throws IllegalArgumentException if the request or attachment is invalid
     * @throws EmailSendingException if an error occurs while sending the email
     */
    @Override
    public void sendMailWithAttachment(EmailRequest request) throws EmailSendingException{
        validateEmailRequest(request);
        validateAttachment(request.getAttachment());
        
        try {
            emailClient.sendMessageWithAttachment(request);
        } catch (Exception e) {
            throw new EmailSendingException("Failed to send email with attachment", e);
        }
    }

    /**
     * Validates the basic structure and content of an email request.
     * 
     * @param request the email request to validate
     * @throws IllegalArgumentException if any validation fails
     */
    private void validateEmailRequest(EmailRequest request) {
        Assert.notNull(request, "EmailRequest cannot be null");
        Assert.notEmpty(request.getTo(), "Recipients (to) cannot be empty");
        Assert.hasText(request.getSubject(), "Subject cannot be empty");
        Assert.hasText(request.getBody(), "Body cannot be empty");
        
        validateEmailList(request.getTo(), "Invalid 'to' email address");
        if (request.getCc() != null) {
            validateEmailList(request.getCc(), "Invalid 'cc' email address");
        }
        if (request.getBcc() != null) {
            validateEmailList(request.getBcc(), "Invalid 'bcc' email address");
        }
    }

    /**
     * Validates that an attachment meets all requirements.
     * 
     * @param attachment the file attachment to validate
     * @throws IllegalArgumentException if the attachment is null, empty, or has no filename
     */
    private void validateAttachment(MultipartFile attachment) {
        Assert.notNull(attachment, "Attachment cannot be null");
        Assert.isTrue(!attachment.isEmpty(), "Attachment cannot be empty");
        Assert.hasText(attachment.getOriginalFilename(), "Attachment filename cannot be empty");
    }

    /**
     * Validates a list of email addresses against basic format requirements.
     * 
     * @param emails the list of email addresses to validate
     * @param errorMessage the base error message to use if validation fails
     * @throws IllegalArgumentException if any email address is invalid
     */
    private void validateEmailList(List<String> emails, String errorMessage) {
        for (String email : emails) {
            if (!StringUtils.hasText(email) || !email.matches(".+@.+\\..+")) {
                throw new IllegalArgumentException(errorMessage + ": " + email);
            }
        }
    }

    /**
     * Parses a comma-separated string of email addresses into a list.
     * 
     * <p>This method:
     * <ul>
     *   <li>Trims whitespace from each address</li>
     *   <li>Filters out empty entries</li>
     *   <li>Returns an empty list for null or blank input</li>
     * </ul>
     * 
     * @param emailString the comma-separated string of email addresses
     * @return a list of cleaned email addresses, or empty list if input is blank
     */
    public List<String> parseEmailList(String emailString) {
        if (!StringUtils.hasText(emailString)) {
            return Collections.emptyList();
        }
        return Arrays.stream(emailString.split(","))
                   .map(String::trim)
                   .filter(StringUtils::hasText)
                   .collect(Collectors.toList());
    }
}