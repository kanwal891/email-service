package com.example.emailservice.dto;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for verifying the field access and assignment behavior of {@link EmailRequest} DTO.
 * 
 * <p>This test class focuses on validating that:
 * <ul>
 *   <li>All fields in the EmailRequest can be properly set</li>
 *   <li>Field values can be correctly retrieved</li>
 *   <li>The attachment field handles file attachments properly</li>
 *   <li>List fields maintain their values correctly</li>
 * </ul>
 * 
 * <p>The test uses Spring's {@link MockMultipartFile} to simulate file attachments
 * without requiring actual file system operations.
 * 
 * @author [Your Name]
 * @version 1.0
 * @see EmailRequest
 * @see MockMultipartFile
 * @since 2023-08-15
 */
class EmailRequestTest {

    /**
     * Tests that all fields of the {@link EmailRequest} can be properly set and retrieved.
     * Verifies:
     * <ul>
     *   <li>List fields (to, cc, bcc) maintain their assigned values</li>
     *   <li>String fields (subject, body) maintain their values</li>
     *   <li>Attachment field properly stores and returns the multipart file</li>
     *   <li>All field assignments maintain referential integrity</li>
     * </ul>
     * 
     * <p>Test procedure:
     * <ol>
     *   <li>Creates a new EmailRequest instance</li>
     *   <li>Sets all fields including a mock attachment</li>
     *   <li>Verifies each field contains the expected value</li>
     * </ol>
     */
    @Test
    void emailRequestFields_ProperlySetAndRetrieved() {
        EmailRequest request = new EmailRequest();
        request.setTo(List.of("test@example.com"));
        request.setSubject("Test Subject");
        request.setBody("Test Body");
        request.setCc(List.of("cc1@example.com", "cc2@example.com"));
        request.setBcc(List.of("bcc@example.com"));
        
        MockMultipartFile attachment = new MockMultipartFile(
            "file", "test.txt", "text/plain", "content".getBytes());
        request.setAttachment(attachment);

        assertEquals(List.of("test@example.com"), request.getTo());
        assertEquals("Test Subject", request.getSubject());
        assertEquals("Test Body", request.getBody());
        assertEquals(List.of("cc1@example.com", "cc2@example.com"), request.getCc());
        assertEquals(List.of("bcc@example.com"), request.getBcc());
        assertEquals(attachment, request.getAttachment());
    }

    /**
     * Tests that empty or null lists are handled correctly.
     * Verifies:
     * <ul>
     *   <li>Null lists are accepted but return empty lists from getters</li>
     *   <li>Empty lists maintain their values</li>
     * </ul>
     */
    @Test
    void emailRequestHandlesEmptyLists() {
        EmailRequest request = new EmailRequest();
        request.setTo(null);
        request.setCc(List.of());
        request.setBcc(null);

        assertNotNull(request.getTo());
        assertTrue(request.getTo().isEmpty());
        assertNotNull(request.getCc());
        assertTrue(request.getCc().isEmpty());
        assertNotNull(request.getBcc());
        assertTrue(request.getBcc().isEmpty());
    }

    /**
     * Tests that attachment field handles null values correctly.
     */
    @Test
    void emailRequestHandlesNullAttachment() {
        EmailRequest request = new EmailRequest();
        request.setAttachment(null);
        
        assertNull(request.getAttachment());
    }
}