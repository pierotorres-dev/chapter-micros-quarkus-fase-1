package org.abc.exception;

/**
 * Exception thrown when the daily consultation limit is exceeded.
 */
public class ConsultationLimitExceededException extends RuntimeException {
    
    public ConsultationLimitExceededException(String message) {
        super(message);
    }
    
    public ConsultationLimitExceededException(String message, Throwable cause) {
        super(message, cause);
    }
}
