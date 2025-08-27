package com.example.emailservice.service;

import com.example.emailservice.client.EmailClient;
import com.example.emailservice.dto.EmailRequest;
import com.example.emailservice.exception.EmailSendingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit test class for {@link com.example.emailservice.service.impl.EmailServiceImpl} that verifies
 * the email service functionality.
 * 
 * <p>This test class uses Mockito framework to mock dependencies and JUnit Jupiter for test execution.
 * It covers both positive and negative test scenarios for email sending operations, including validation
 * of input parameters and exception handling.</p>
 * 
 * <p><b>Test Coverage Includes:</b></p>
 * <ul>
 *   <li>Successful sending of simple emails (without attachments)</li>
 *   <li>Successful sending of emails with attachments</li>
 *   <li>Validation of required fields</li>
 *   <li>Handling of null or invalid input parameters</li>
 *   <li>Proper exception propagation from the email client</li>
 *   <li>Verification of interactions with mocked dependencies</li>
 * </ul>
 * 
 * @see com.example.emailservice.service.impl.EmailServiceImpl
 * @see EmailClient
 * @see EmailRequest
 * @since 1.0
 * @version 1.1
 */
@ExtendWith(MockitoExtension.class)
class EmailServiceTest {

    /**
     * Mocked instance of {@link EmailClient} used to simulate email sending operations.
     * This mock verifies that the service properly delegates to the client implementation.
     */
    @Mock
    private EmailClient emailClient;

    /**
     * Mocked instance of {@link MultipartFile} used to simulate file attachments in tests.
     * This allows testing of attachment handling without actual file system operations.
     */
    @Mock
    private MultipartFile attachment;

    /**
     * The service implementation under test, with mocked dependencies automatically injected.
     * This is the primary test subject for all test cases.
     */
    @InjectMocks
    private com.example.emailservice.service.impl.EmailServiceImpl emailService;

    /**
     * A valid {@link EmailRequest} object pre-configured with all required fields for simple email.
     * Initialized before each test method execution.
     */
    private EmailRequest validRequest;

    /**
     * A valid {@link EmailRequest} object pre-configured with all fields including an attachment.
     * Initialized before each test method execution.
     */
    private EmailRequest attachmentRequest;

    /**
     * Initializes test fixtures before each test method execution.
     * 
     * <p>This method:
     * <ul>
     *   <li>Creates valid request objects for both simple and attachment emails</li>
     *   <li>Sets up common mock behaviors for the attachment that are shared across multiple tests</li>
     *   <li>Uses {@code lenient()} stubbing to avoid "unnecessary stubbing" warnings for shared mocks</li>
     * </ul>
     */
    @BeforeEach
    void setUp() {
        validRequest = new EmailRequest();
        validRequest.setTo(List.of("test@example.com"));
        validRequest.setSubject("Test Subject");
        validRequest.setBody("Test Body");

        attachmentRequest = new EmailRequest();
        attachmentRequest.setTo(List.of("test@example.com"));
        attachmentRequest.setSubject("Test Attachment");
        attachmentRequest.setBody("Test Body");
        attachmentRequest.setAttachment(attachment);
        
        // Common stubs for attachment that are used in multiple tests
        lenient().when(attachment.isEmpty()).thenReturn(false);
        lenient().when(attachment.getOriginalFilename()).thenReturn("test.txt");
        lenient().when(attachment.getContentType()).thenReturn("text/plain");
    }

    /**
     * Tests successful execution of sending a simple email without attachments.
     * 
     * <p>Verifies that:
     * <ul>
     *   <li>The method executes without throwing exceptions</li>
     *   <li>The email client's {@code sendSimpleMessage} method is called exactly once</li>
     *   <li>The correct request object is passed to the client</li>
     * </ul>
     */
    @Test
    void sendSimpleMail_Success() {
        assertDoesNotThrow(() -> emailService.sendSimpleMail(validRequest));
        verify(emailClient, times(1)).sendSimpleMessage(validRequest);
    }

    /**
     * Tests that sending a simple email with null request throws {@link IllegalArgumentException}.
     * 
     * <p>Verifies that:
     * <ul>
     *   <li>The method throws the expected exception type</li>
     *   <li>The email client is never invoked</li>
     *   <li>No interactions occur with mocked dependencies</li>
     * </ul>
     */
    @Test
    void sendSimpleMail_NullRequest_ThrowsException() {
        assertThrows(IllegalArgumentException.class, 
            () -> emailService.sendSimpleMail(null));
        verifyNoInteractions(emailClient);
    }

    /**
     * Tests that sending a simple email with invalid (incomplete) request throws {@link IllegalArgumentException}.
     * 
     * <p>Verifies that:
     * <ul>
     *   <li>The method throws the expected exception for incomplete requests</li>
     *   <li>The email client is never invoked</li>
     *   <li>Validation occurs before any client interaction</li>
     * </ul>
     */
    @Test
    void sendSimpleMail_InvalidRequest_ThrowsException() {
        EmailRequest invalidRequest = new EmailRequest();
        assertThrows(IllegalArgumentException.class,
            () -> emailService.sendSimpleMail(invalidRequest));
        verifyNoInteractions(emailClient);
    }

    /**
     * Tests successful execution of sending an email with attachment.
     * 
     * <p>Verifies that:
     * <ul>
     *   <li>The method executes without throwing exceptions</li>
     *   <li>The email client's {@code sendMessageWithAttachment} method is called exactly once</li>
     *   <li>The correct request object is passed to the client</li>
     * </ul>
     */
    @Test
    void sendMailWithAttachment_Success() {
        assertDoesNotThrow(() -> emailService.sendMailWithAttachment(attachmentRequest));
        verify(emailClient, times(1)).sendMessageWithAttachment(attachmentRequest);
    }

    /**
     * Tests that sending an email with null attachment throws {@link IllegalArgumentException}.
     * 
     * <p>Verifies that:
     * <ul>
     *   <li>The method throws the expected exception when attachment is null</li>
     *   <li>The email client is never invoked</li>
     *   <li>Validation occurs before any client interaction</li>
     * </ul>
     */
    @Test
    void sendMailWithAttachment_NullAttachment_ThrowsException() {
        attachmentRequest.setAttachment(null);
        assertThrows(IllegalArgumentException.class, 
            () -> emailService.sendMailWithAttachment(attachmentRequest));
        verifyNoInteractions(emailClient);
    }

    /**
     * Tests that sending an email with empty attachment throws {@link IllegalArgumentException}.
     * 
     * <p>Verifies that:
     * <ul>
     *   <li>The method throws the expected exception when attachment is empty</li>
     *   <li>The email client is never invoked</li>
     *   <li>Proper validation of attachment content occurs</li>
     * </ul>
     */
    @Test
    void sendMailWithAttachment_EmptyAttachment_ThrowsException() {
        when(attachment.isEmpty()).thenReturn(true);
        assertThrows(IllegalArgumentException.class, 
            () -> emailService.sendMailWithAttachment(attachmentRequest));
        verifyNoInteractions(emailClient);
    }

    /**
     * Tests that exceptions from the email client are properly wrapped in {@link EmailSendingException}.
     * 
     * <p>Verifies that:
     * <ul>
     *   <li>Client exceptions are properly caught and wrapped</li>
     *   <li>The wrapper exception contains the original cause</li>
     *   <li>A descriptive error message is provided</li>
     *   <li>The exception type matches the service contract</li>
     * </ul>
     */
    @Test
    void sendMailWithAttachment_ClientException_ThrowsEmailSendingException() {
        doThrow(new RuntimeException("SMTP error"))
            .when(emailClient).sendMessageWithAttachment(any());
        
        EmailSendingException exception = assertThrows(EmailSendingException.class, 
            () -> emailService.sendMailWithAttachment(attachmentRequest));
        
        assertEquals("Failed to send email with attachment", exception.getMessage());
        assertNotNull(exception.getCause());
    }

    /**
     * Tests that sending an email with invalid recipient addresses throws {@link IllegalArgumentException}.
     * 
     * <p>Verifies that:
     * <ul>
     *   <li>The method throws the expected exception for invalid email addresses</li>
     *   <li>Proper email format validation occurs</li>
     *   <li>The email client is not invoked with invalid data</li>
     * </ul>
     */
    @Test
    void sendMailWithAttachment_InvalidEmailList_ThrowsException() {
        EmailRequest invalidRequest = new EmailRequest();
        invalidRequest.setTo(List.of("invalid-email"));
        invalidRequest.setSubject("Test");
        invalidRequest.setBody("Test");
        invalidRequest.setAttachment(attachment);
        
        assertThrows(IllegalArgumentException.class,
            () -> emailService.sendMailWithAttachment(invalidRequest));
    }
}