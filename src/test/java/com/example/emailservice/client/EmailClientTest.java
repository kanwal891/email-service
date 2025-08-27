package com.example.emailservice.client;

import com.example.emailservice.dto.EmailRequest;
import jakarta.mail.internet.MimeMessage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

/**
 * Unit test class for {@link EmailClient} that verifies email sending functionality.
 * 
 * <p>This test class uses Mockito to isolate and test the email client implementation by:
 * <ul>
 *   <li>Mocking the {@link JavaMailSender} and related dependencies</li>
 *   <li>Verifying proper interaction with Spring's mail infrastructure</li>
 *   <li>Testing both simple emails and emails with attachments</li>
 * </ul>
 * 
 * <p>The tests validate that:
 * <ul>
 *   <li>Email messages are properly constructed</li>
 *   <li>The mail sender is invoked correctly</li>
 *   <li>Attachment handling works as expected</li>
 * </ul>
 * 
 * @author [Your Name]
 * @version 1.0
 * @see EmailClient
 * @see JavaMailSender
 * @since 2023-08-15
 */
@ExtendWith(MockitoExtension.class)
class EmailClientTest {

    /**
     * Mocked instance of {@link JavaMailSender} used to verify mail sending operations.
     */
    @Mock
    private JavaMailSender mailSender;

    /**
     * Mocked instance of {@link MimeMessage} used to simulate email message creation.
     */
    @Mock
    private MimeMessage mimeMessage;

    /**
     * Mocked instance of {@link MultipartFile} used to simulate file attachments.
     */
    @Mock
    private MultipartFile attachment;

    /**
     * The client under test, with mocked dependencies injected.
     */
    @InjectMocks
    private EmailClient emailClient;

    /**
     * Tests successful sending of a simple email message without attachments.
     * 
     * <p>Verifies that:
     * <ul>
     *   <li>A new MimeMessage is created</li>
     *   <li>The mail sender's send method is invoked exactly once</li>
     *   <li>No exceptions are thrown during normal operation</li>
     * </ul>
     * 
     * @throws Exception if any mail operations fail
     */
    @Test
    void sendSimpleMessage_Success() throws Exception {
        EmailRequest request = new EmailRequest();
        request.setTo(List.of("test@example.com"));
        request.setSubject("Test Subject");
        request.setBody("Test Body");

        when(mailSender.createMimeMessage()).thenReturn(mimeMessage);

        emailClient.sendSimpleMessage(request);

        verify(mailSender, times(1)).send(mimeMessage);
    }

    /**
     * Tests successful sending of an email message with attachment.
     * 
     * <p>Verifies that:
     * <ul>
     *   <li>A new MimeMessage is created</li>
     *   <li>Attachment metadata is properly accessed</li>
     *   <li>The mail sender's send method is invoked exactly once</li>
     * </ul>
     * 
     * @throws Exception if any mail operations fail
     */
    @Test
    void sendMessageWithAttachment_Success() throws Exception {
        EmailRequest request = new EmailRequest();
        request.setTo(List.of("test@example.com"));
        request.setSubject("Test Subject");
        request.setBody("Test Body");
        request.setAttachment(attachment);

        when(mailSender.createMimeMessage()).thenReturn(mimeMessage);
        when(attachment.getOriginalFilename()).thenReturn("test.txt");

        emailClient.sendMessageWithAttachment(request);

        verify(mailSender, times(1)).send(mimeMessage);
    }

    /**
     * Tests that the email client properly handles null requests.
     * 
     * <p>Verifies that:
     * <ul>
     *   <li>An IllegalArgumentException is thrown when request is null</li>
     *   <li>The mail sender is never invoked</li>
     * </ul>
     */
    @Test
    void sendSimpleMessage_NullRequest_ThrowsException() {
        assertThrows(IllegalArgumentException.class,
            () -> emailClient.sendSimpleMessage(null));
        verifyNoInteractions(mailSender);
    }

    /**
     * Tests that the email client properly handles invalid attachments.
     * 
     * <p>Verifies that:
     * <ul>
     *   <li>An IllegalArgumentException is thrown when attachment is invalid</li>
     *   <li>The mail sender is never invoked</li>
     * </ul>
     */
    @Test
    void sendMessageWithAttachment_InvalidAttachment_ThrowsException() {
        EmailRequest request = new EmailRequest();
        request.setTo(List.of("test@example.com"));
        request.setSubject("Test Subject");
        request.setBody("Test Body");
        request.setAttachment(null);

        assertThrows(IllegalArgumentException.class,
            () -> emailClient.sendMessageWithAttachment(request));
        verifyNoInteractions(mailSender);
    }
}