package com.cms.nppe.exception;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * Standard error response DTO for API errors
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Error response model")
public class ErrorResponse {

    @Schema(description = "Timestamp of the error in milliseconds", example = "1717941644252")
    private Long timestamp;

    @Schema(description = "HTTP status code", example = "400")
    private int status;

    @Schema(description = "Error type", example = "Validation Error")
    private String error;

    @Schema(description = "Error message", example = "Invalid input parameters")
    private String message;

    @Schema(description = "API path where error occurred")
    private String path;

    @Schema(description = "Field-level validation errors")
    private Map<String, String> fieldErrors;
}

