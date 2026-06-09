package com.cms.nppe.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Response DTO for provider information
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Provider information response")
public class ProviderResponse {

    @Schema(description = "National Provider Identifier (10 digits)", example = "1234567890")
    private String npi;

    @Schema(description = "Full name of the provider", example = "Dr. John Smith")
    private String providerName;

    @Schema(description = "Type of provider", example = "Individual")
    private String providerType;

    @Schema(description = "Healthcare provider taxonomy code", example = "207L00000X")
    private String taxonomy;

    @Schema(description = "State abbreviation", example = "CA")
    private String state;

    @Schema(description = "Email address", example = "john@example.com")
    private String email;

    @Schema(description = "Phone number", example = "9876543210")
    private String phoneNumber;

    @Schema(description = "Provider status", example = "ACTIVE")
    private String status;

    @Schema(description = "When the provider was created")
    private LocalDateTime createdAt;

    @Schema(description = "When the provider was last updated")
    private LocalDateTime updatedAt;
}

