package com.example.emailservice.exception;

/**
 * Custom runtime exception thrown when an error occurs during email transmission.
 * 
 * <p>This exception wraps lower-level exceptions that might occur during the email sending process,
 * providing a consistent exception type for callers to handle email-related failures.</p>
 *
 * <p><b>Usage Examples:</b></p>
 * <pre>{@code
 * try {
 *     emailService.sendMail(request);
 * } catch (EmailSendingException ex) {
 *     // Handle email sending failure
 *     logger.error("Failed to send email: " + ex.getMessage(), ex);
 *     // Optionally rethrow or handle differently based on cause
 * }
 * }</pre>
 *
 * <p>The exception includes both a descriptive message and the root cause, following the best practice
 * of exception chaining to preserve the stack trace of the original error.</p>
 *
 * @see RuntimeException
 * @since 1.0.0
 * @version 1.0.0
 * @author [Your Name]
 */
public class EmailSendingException extends RuntimeException {

    /**
     * Constructs a new EmailSendingException with the specified detail message.
     *
     * <p>The message should clearly describe the email sending failure and,
     * where applicable, include details about the failed operation.</p>
     *
     * @param message the detail message (which is saved for later retrieval
     *                by the {@link #getMessage()} method). Must not be {@code null}.
     */
    public EmailSendingException(String message) {
        super(message);
    }

    /**
     * Constructs a new EmailSendingException with the specified detail message and cause.
     *
     * <p>This constructor is typically used when the exception results from
     * another exception (e.g., an IOException from the mail client).</p>
     *
     * @param message the detail message (which is saved for later retrieval
     *                by the {@link #getMessage()} method). Must not be {@code null}.
     * @param cause the cause (which is saved for later retrieval by the
     *              {@link #getCause()} method). May be {@code null} indicating
     *              the cause is nonexistent or unknown.
     */
    public EmailSendingException(String message, Throwable cause) {
        super(message, cause);
    }
}