package com.cms.nppe.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.*;

/**
 * Request DTO for creating a new provider
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Request to create a new provider")
public class CreateProviderRequest {

    @NotBlank(message = "NPI is required")
    @Pattern(regexp = "^\\d{10}$", message = "NPI must be exactly 10 digits")
    @Schema(description = "National Provider Identifier (10 digits)", example = "1234567890")
    private String npi;

    @NotBlank(message = "Provider name is required")
    @Size(min = 2, max = 500, message = "Provider name must be between 2 and 500 characters")
    @Schema(description = "Full name of the provider", example = "Dr. John Smith")
    private String providerName;

    @NotBlank(message = "Provider type is required")
    @Schema(description = "Type of provider (e.g., Individual, Organization)", example = "Individual")
    private String providerType;

    @NotBlank(message = "Taxonomy is required")
    @Schema(description = "Healthcare provider taxonomy code", example = "207L00000X")
    private String taxonomy;

    @NotBlank(message = "State is required")
    @Pattern(regexp = "^[A-Z]{2}$", message = "State must be exactly 2 uppercase letters")
    @Schema(description = "State abbreviation", example = "CA")
    private String state;

    @Email(message = "Email must be valid")
    @Schema(description = "Email address of the provider", example = "john@example.com")
    private String email;

    @Pattern(regexp = "^\\d{10}$", message = "Phone number must be exactly 10 digits")
    @Schema(description = "Phone number (10 digits)", example = "9876543210")
    private String phoneNumber;

    @Schema(description = "Provider status", example = "ACTIVE")
    @NotBlank(message = "Status is required")
    @Pattern(regexp = "^(ACTIVE|INACTIVE|PENDING)$", message = "Status must be ACTIVE, INACTIVE, or PENDING")
    private String status;
}

