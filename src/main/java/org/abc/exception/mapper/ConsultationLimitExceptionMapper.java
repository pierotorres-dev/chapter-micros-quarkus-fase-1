package org.abc.exception.mapper;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import org.abc.exception.ConsultationLimitExceededException;

/**
 * Exception mapper for handling ConsultationLimitExceededException.
 * Provides proper HTTP responses for consultation limit violations.
 */
@Provider
public class ConsultationLimitExceptionMapper implements ExceptionMapper<ConsultationLimitExceededException> {

    @Override
    public Response toResponse(ConsultationLimitExceededException exception) {
        return Response.status(Response.Status.TOO_MANY_REQUESTS)
                .entity(new ErrorResponse(exception.getMessage(), "CONSULTATION_LIMIT_EXCEEDED"))
                .build();
    }

    public static class ErrorResponse {
        public final String message;
        public final String code;

        public ErrorResponse(String message, String code) {
            this.message = message;
            this.code = code;
        }
    }
}
