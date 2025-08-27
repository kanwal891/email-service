package com.example.emailservice.client;

import com.example.emailservice.dto.EmailRequest;
import com.example.emailservice.exception.EmailSendingException;

import jakarta.mail.internet.MimeMessage;

import org.springframework.core.io.InputStreamSource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.Objects;

/**
 * The {@code EmailClient} class is responsible for sending email messages using the JavaMailSender.
 * It provides functionality to send both simple text emails and emails with attachments.
 * 
 * <p>This class handles:
 * <ul>
 *   <li>Creation and configuration of MIME messages</li>
 *   <li>Setting recipients (to, cc, bcc) from List<String></li>
 *   <li>HTML content in email bodies</li>
 *   <li>File attachments</li>
 * </ul>
 * 
 * <p><b>Usage Example:</b></p>
 * <pre>
 * {@code
 * @Autowired
 * private EmailClient emailClient;
 * 
 * EmailRequest request = new EmailRequest();
 * request.setTo(List.of("recipient@example.com"));
 * request.setSubject("Test Email");
 * request.setBody("<h1>Hello</h1><p>This is a test email</p>");
 * request.setCc(List.of("cc@example.com"));
 * 
 * // Send simple email
 * emailClient.sendSimpleMessage(request);
 * 
 * // Send email with attachment
 * MultipartFile attachment = ...; // get attachment file
 * request.setAttachment(attachment);
 * emailClient.sendMessageWithAttachment(request);
 * }
 * </pre>
 * 
 * @author [Your Name]
 * @version 1.0
 * @see JavaMailSender
 * @see MimeMessageHelper
 * @see EmailRequest
 * @since [Version or Date]
 */
@Component
public class EmailClient {

    private final JavaMailSender mailSender;

    /**
     * Constructs an EmailClient with the specified JavaMailSender.
     * 
     * @param mailSender the JavaMailSender instance used to send emails
     * @throws IllegalArgumentException if mailSender is null
     */
    public EmailClient(JavaMailSender mailSender) {
        if (mailSender == null) {
            throw new IllegalArgumentException("JavaMailSender cannot be null");
        }
        this.mailSender = mailSender;
    }

    /**
     * Sends a simple email message without attachments.
     * 
     * @param request the EmailRequest containing:
     *                <ul>
     *                  <li>List of to recipients (required)</li>
     *                  <li>Subject (required)</li>
     *                  <li>HTML body (required)</li>
     *                  <li>Optional CC/BCC lists</li>
     *                </ul>
     * @throws IllegalArgumentException if required fields are null or empty
     * @throws EmailSendingException if email fails to send
     */
    public void sendSimpleMessage(EmailRequest request) {
        validateRequest(request);
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, false);
            
            helper.setTo(request.getTo().toArray(new String[0]));
            helper.setSubject(request.getSubject());
            helper.setText(request.getBody(), true);
            
            if (request.getCc() != null && !request.getCc().isEmpty()) {
                helper.setCc(request.getCc().toArray(new String[0]));
            }
            if (request.getBcc() != null && !request.getBcc().isEmpty()) {
                helper.setBcc(request.getBcc().toArray(new String[0]));
            }
            
            mailSender.send(message);
        } catch (Exception e) {
            throw new EmailSendingException("Failed to send email", e);
        }
    }

    /**
     * Sends an email message with an attachment.
     * 
     * @param request the EmailRequest containing all simple message fields plus:
     *                <ul>
     *                  <li>Attachment (required for this method)</li>
     *                </ul>
     * @throws IllegalArgumentException if required fields are null/empty or attachment is invalid
     * @throws EmailSendingException if email fails to send
     */

    public void sendMessageWithAttachment(EmailRequest request) {
        validateRequest(request);
        if (request.getAttachment() == null || request.getAttachment().isEmpty()) {
            throw new IllegalArgumentException("Attachment cannot be null or empty");
        }

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(request.getTo().toArray(new String[0]));
            helper.setSubject(request.getSubject());
            helper.setText(request.getBody(), true);

            if (request.getCc() != null && !request.getCc().isEmpty()) {
                helper.setCc(request.getCc().toArray(new String[0]));
            }
            if (request.getBcc() != null && !request.getBcc().isEmpty()) {
                helper.setBcc(request.getBcc().toArray(new String[0]));
            }

            MultipartFile attachment = request.getAttachment();

            InputStreamSource source = new org.springframework.core.io.ByteArrayResource(attachment.getBytes());

            helper.addAttachment(
                    Objects.requireNonNull(attachment.getOriginalFilename()),
                    source,
                    Objects.requireNonNull(attachment.getContentType())
            );

            mailSender.send(message);
        } catch (Exception e) {
            throw new EmailSendingException("Failed to send email with attachment", e);
        }
    }


    /**
     * Validates common email request requirements.
     * 
     * @param request the EmailRequest to validate
     * @throws IllegalArgumentException if any required field is invalid
     */
    private void validateRequest(EmailRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("EmailRequest cannot be null");
        }
        if (request.getTo() == null || request.getTo().isEmpty()) {
            throw new IllegalArgumentException("Recipients (to) cannot be null or empty");
        }
        if (request.getSubject() == null || request.getSubject().trim().isEmpty()) {
            throw new IllegalArgumentException("Subject cannot be null or empty");
        }
        if (request.getBody() == null || request.getBody().trim().isEmpty()) {
            throw new IllegalArgumentException("Body cannot be null or empty");
        }
    }
}