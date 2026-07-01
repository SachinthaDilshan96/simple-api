package com.sachintha.api.dtos.response;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

import java.time.Instant;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "The error response structure")
public class ErrorResponse {
    @Schema(description = "Time the error occurred", example = "2024-01-15T10:30:00Z")
    Instant timestamp;

    @Schema(description = "HTTP status code", example = "400")
    int status;

    @Schema(description = "HTTP status reason", example = "Bad Request")
    String error;

    @Schema(description = "Detailed error message", example = "Invalid Input")
    String message;

    @Schema(description = "Request path that caused the error", example = "/api/v1/simple-api/hello-world")
    String path;

    public static ErrorResponse of(HttpStatus httpStatus, String message, HttpServletRequest request) {
        return new ErrorResponse(
                Instant.now(),
                httpStatus.value(),
                httpStatus.getReasonPhrase(),
                message,
                request.getRequestURI()
        );
    }
}
