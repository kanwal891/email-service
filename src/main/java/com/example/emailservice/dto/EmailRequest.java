package com.example.emailservice.dto;

import java.util.List;
import org.springframework.web.multipart.MultipartFile;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Data Transfer Object (DTO) representing an email request.
 * 
 * <p>
 * This class encapsulates all the necessary information required to send an
 * email, including recipient details, email content, and optional attachments.
 * It serves as the request body for email operations in the application.
 * </p>
 * 
 * <p>
 * <b>Field Descriptions:</b>
 * </p>
 * <ul>
 * <li><b>to</b> - List of primary recipient email addresses (required)</li>
 * <li><b>subject</b> - Subject line of the email (required)</li>
 * <li><b>body</b> - Content of the email, can include HTML (required)</li>
 * <li><b>cc</b> - List of email addresses to carbon copy (optional)</li>
 * <li><b>bcc</b> - List of email addresses to blind carbon copy (optional)</li>
 * <li><b>attachment</b> - File attachment for the email (optional)</li>
 * </ul>
 * 
 * <p>
 * <b>Usage Example:</b>
 * </p>
 * 
 * <pre>
 * {@code
 * EmailRequest request = new EmailRequest();
 * request.setTo(List.of("recipient@example.com"));
 * request.setSubject("Important Update");
 * request.setBody("<h1>Hello</h1><p>This is an important message.</p>");
 * request.setCc(List.of("manager@example.com", "team@example.com"));
 * // Set other fields as needed
 * }
 * </pre>
 * 
 * @see MultipartFile
 * @since 1.0
 * @author [Your Name]
 */
public class EmailRequest {
    private List<String> to;
    private String subject;
    private String body;
    private List<String> cc;
    private List<String> bcc;
    @Schema(hidden = true)
    private MultipartFile attachment;

    /**
     * Gets the list of primary recipients.
     * @return List of email addresses
     */
    public List<String> getTo() {
        return to;
    }

    /**
     * Sets the list of primary recipients.
     * @param to List of email addresses
     */
    public void setTo(List<String> to) {
        this.to = to;
    }

    /**
     * Gets the email subject.
     * @return Email subject
     */
    public String getSubject() {
        return subject;
    }

    /**
     * Sets the email subject.
     * @param subject Email subject text
     */
    public void setSubject(String subject) {
        this.subject = subject;
    }

    /**
     * Gets the email body content.
     * @return Email body (can contain HTML)
     */
    public String getBody() {
        return body;
    }

    /**
     * Sets the email body content.
     * @param body Email content (can be HTML)
     */
    public void setBody(String body) {
        this.body = body;
    }

    /**
     * Gets the list of CC recipients.
     * @return List of email addresses or null if not set
     */
    public List<String> getCc() {
        return cc;
    }

    /**
     * Sets the list of CC recipients.
     * @param cc List of email addresses
     */
    public void setCc(List<String> cc) {
        this.cc = cc;
    }

    /**
     * Gets the list of BCC recipients.
     * @return List of email addresses or null if not set
     */
    public List<String> getBcc() {
        return bcc;
    }

    /**
     * Sets the list of BCC recipients.
     * @param bcc List of email addresses
     */
    public void setBcc(List<String> bcc) {
        this.bcc = bcc;
    }

    /**
     * Gets the email attachment.
     * @return MultipartFile attachment or null if not set
     */
    public MultipartFile getAttachment() {
        return attachment;
    }

    /**
     * Sets the email attachment.
     * @param attachment File to attach
     */
    public void setAttachment(MultipartFile attachment) {
        this.attachment = attachment;
    }
}