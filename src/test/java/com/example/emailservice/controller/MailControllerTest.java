package com.example.emailservice.controller;

import com.example.emailservice.dto.EmailRequest;
import com.example.emailservice.service.EmailService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Test class for {@link MailController} that verifies the REST API endpoints for email functionality.
 * 
 * <p>This test class uses Spring's {@link WebMvcTest} to focus specifically on the web layer,
 * mocking the service layer to isolate controller behavior. Tests cover:
 * <ul>
 *   <li>Successful email sending scenarios</li>
 *   <li>Proper handling of multipart file attachments</li>
 *   <li>Validation of required request parameters</li>
 *   <li>HTTP status code and response content verification</li>
 * </ul>
 * 
 * @author [Your Name]
 * @version 1.0
 * @see MailController
 * @see EmailService
 * @see MockMvc
 * @since 2023-08-15
 */
@WebMvcTest(MailController.class)
class MailControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmailService emailService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void sendSimpleMail_ValidRequest_ReturnsSuccess() throws Exception {
        EmailRequest request = new EmailRequest();
        request.setTo(List.of("test@example.com"));
        request.setSubject("Test Subject");
        request.setBody("Test Body");

        doNothing().when(emailService).sendSimpleMail(any(EmailRequest.class));

        mockMvc.perform(post("/api/email/send")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(content().string("Email sent successfully."));
    }

    @Test
    void sendWithAttachment_ValidRequest_ReturnsSuccess() throws Exception {
        MockMultipartFile attachment = new MockMultipartFile(
            "attachment", "test.txt", "text/plain", "Test content".getBytes());

        doNothing().when(emailService).sendMailWithAttachment(any(EmailRequest.class));

        mockMvc.perform(multipart("/api/email/send-with-attachment")
                .file(attachment)
                .param("to", "test@example.com")
                .param("subject", "Test Subject")
                .param("body", "Test Body"))
                .andExpect(status().isOk())
                .andExpect(content().string("Email with attachment sent successfully"));
    }

    @Test
    void sendWithAttachment_MissingRequiredFields_ReturnsBadRequest() throws Exception {
        MockMultipartFile attachment = new MockMultipartFile(
            "attachment", "test.txt", "text/plain", "Test content".getBytes());

        mockMvc.perform(multipart("/api/email/send-with-attachment")
                .file(attachment)
                .param("subject", "Test Subject")
                .param("body", "Test Body"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void sendSimpleMail_InvalidRequest_ReturnsBadRequest() throws Exception {
        EmailRequest request = new EmailRequest(); // Missing required fields

        mockMvc.perform(post("/api/email/send")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }
}