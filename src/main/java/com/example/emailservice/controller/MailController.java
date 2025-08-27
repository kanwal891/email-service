package com.example.emailservice.controller;

import com.example.emailservice.dto.EmailRequest;
import com.example.emailservice.service.EmailService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * REST controller for handling email operations in the email service.
 * 
 * <p>This controller provides endpoints for sending different types of emails through
 * the service layer. It handles both simple text/HTML emails and emails with file
 * attachments.</p>
 * 
 * <p><b>API Endpoints:</b></p>
 * <ul>
 *   <li><b>POST /api/email/send</b> - For sending simple emails without attachments</li>
 *   <li><b>POST /api/email/send-with-attachment</b> - For sending emails with file attachments</li>
 * </ul>
 * 
 * <p><b>Request Validation:</b></p>
 * <ul>
 *   <li>All requests are validated using Jakarta Bean Validation</li>
 *   <li>Invalid requests result in HTTP 400 responses</li>
 * </ul>
 * 
 * @see EmailService
 * @see EmailRequest
 * @since 1.0.0
 * @version 1.1.0
 * @author [Your Name]
 */
@RestController
@RequestMapping("/api/email")
@Tag(name = "Email API", description = "Operations for sending emails through the email service")
public class MailController {

    private final EmailService emailService;

    /**
     * Constructs a new MailController with the specified EmailService implementation.
     *
     * @param emailService the email service implementation that will handle the
     *                     core email sending logic. Must not be {@code null}.
     * @throws IllegalArgumentException if the emailService parameter is null
     */
    public MailController(EmailService emailService) {
        if (emailService == null) {
            throw new IllegalArgumentException("EmailService dependency must not be null");
        }
        this.emailService = emailService;
    }

    /**
     * Sends a simple email message without attachments.
     *
     * <p>This endpoint accepts a JSON payload containing all necessary email details
     * including recipients, subject, body content, and optional CC/BCC recipients.</p>
     *
     * <p><b>Request Body Example:</b></p>
     * <pre>{@code
     * {
     *   "to": ["recipient@example.com"],
     *   "subject": "Test Email",
     *   "body": "This is a test email body content",
     *   "cc": ["cc1@example.com", "cc2@example.com"],
     *   "bcc": ["bcc1@example.com"]
     * }
     * }</pre>
     *
     * @param request the email request containing all necessary details for sending
     *                the email. Must contain valid recipient addresses and non-empty
     *                subject/body.
     * @return ResponseEntity with a success message if the email was sent successfully
     * @throws org.springframework.web.bind.MethodArgumentNotValidException if request validation fails
     * @throws com.example.emailservice.exception.EmailSendingException if there's an error sending the email
     */
    @Operation(
        summary = "Send simple email", 
        description = "Endpoint for sending simple text or HTML emails without attachments",
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON_VALUE,
                schema = @Schema(implementation = EmailRequest.class),
                examples = @ExampleObject(
                    value = "{\"to\": [\"recipient@example.com\"], \"subject\": \"Test Email\", " +
                           "\"body\": \"Email content\", \"cc\": [\"cc@example.com\"], " +
                           "\"bcc\": [\"bcc@example.com\"]}"
                )
            )
        )
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Email sent successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid request parameters"),
        @ApiResponse(responseCode = "500", description = "Internal server error while sending email")
    })
    @PostMapping(value = "/send", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> sendSimpleMail(@Valid @RequestBody EmailRequest request) {
        emailService.sendSimpleMail(request);
        return ResponseEntity.ok("Email sent successfully.");
    }

    /**
     * Sends an email message with one or more file attachments.
     *
     * <p>This endpoint accepts multipart form data containing both the email metadata
     * and the file attachment.</p>
     *
     * <p><b>Request Parameters:</b></p>
     * <ul>
     *   <li><b>request</b> - EmailRequest JSON containing email metadata (required)</li>
     *   <li><b>attachment</b> - File to attach (required)</li>
     * </ul>
     *
     * <p><b>EmailRequest Fields:</b></p>
     * <ul>
     *   <li><b>to</b> - List of primary recipient email addresses (required)</li>
     *   <li><b>subject</b> - Email subject line (required)</li>
     *   <li><b>body</b> - Email content (required)</li>
     *   <li><b>cc</b> - List of CC recipients (optional)</li>
     *   <li><b>bcc</b> - List of BCC recipients (optional)</li>
     * </ul>
     *
     * @param request the email request containing all metadata. Must be valid.
     * @param attachment the file to attach to the email. Must not be empty.
     * @return ResponseEntity with a success message if the email was sent successfully
     * @throws org.springframework.web.bind.MethodArgumentNotValidException if parameter validation fails
     * @throws com.example.emailservice.exception.EmailSendingException if there's an error sending the email
     * @throws IllegalArgumentException if the attachment is missing or empty
     */
    @Operation(
        summary = "Send email with attachment", 
        description = "Endpoint for sending emails with file attachments using multipart form data"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Email with attachment sent successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid request parameters or missing attachment"),
        @ApiResponse(responseCode = "500", description = "Internal server error while sending email")
    })
    @PostMapping(value = "/send-with-attachment", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> sendWithAttachment(
            @RequestPart @Valid EmailRequest request,
            @RequestPart MultipartFile attachment) {
        request.setAttachment(attachment);
        emailService.sendMailWithAttachment(request);
        return ResponseEntity.ok("Email with attachment sent successfully");
    }
}