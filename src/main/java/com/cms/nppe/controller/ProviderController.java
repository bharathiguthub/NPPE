package com.cms.nppe.controller;

import com.cms.nppe.dto.CreateProviderRequest;
import com.cms.nppe.dto.ProviderResponse;
import com.cms.nppe.dto.UpdateProviderStatusRequest;
import com.cms.nppe.service.ProviderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import java.util.List;

/**
 * REST Controller for Provider Registry API
 *
 * Provides endpoints for managing healthcare providers
 * Base path: /api/providers
 */
@RestController
@RequestMapping("/api/providers")
@Validated
@Slf4j
@Tag(name = "Providers", description = "APIs for managing healthcare providers")
public class ProviderController {

    private final ProviderService providerService;

    public ProviderController(ProviderService providerService) {
        this.providerService = providerService;
    }

    /**
     * Create a new provider
     *
     * @param request the provider creation request
     * @return ResponseEntity with created provider response
     */
    @PostMapping
    @Operation(summary = "Create a new provider", description = "Creates a new healthcare provider in the registry")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Provider created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProviderResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "409", description = "Provider with this NPI already exists")
    })
    public ResponseEntity<ProviderResponse> createProvider(@Valid @RequestBody CreateProviderRequest request) {
        log.info("POST /api/providers - Creating new provider with NPI: {}", request.getNpi());
        ProviderResponse response = providerService.createProvider(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Get a provider by NPI
     *
     * @param npi the provider's NPI (10 digits)
     * @return ResponseEntity with provider response
     */
    @GetMapping("/{npi}")
    @Operation(summary = "Get provider by NPI", description = "Retrieves a specific provider by their National Provider Identifier")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Provider found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProviderResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid NPI format"),
            @ApiResponse(responseCode = "404", description = "Provider not found")
    })
    public ResponseEntity<ProviderResponse> getProviderByNpi(
            @PathVariable
            @Parameter(description = "National Provider Identifier (10 digits)", example = "1234567890")
            @Pattern(regexp = "^\\d{10}$", message = "NPI must be exactly 10 digits")
            String npi) {
        log.info("GET /api/providers/{} - Retrieving provider", npi);
        ProviderResponse response = providerService.getProviderByNpi(npi);
        return ResponseEntity.ok(response);
    }

    /**
     * Get all providers
     *
     * @return ResponseEntity with list of provider responses
     */
    @GetMapping
    @Operation(summary = "Get all providers", description = "Retrieves all providers from the registry")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of providers retrieved successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProviderResponse.class)))
    })
    public ResponseEntity<List<ProviderResponse>> getAllProviders() {
        log.info("GET /api/providers - Retrieving all providers");
        List<ProviderResponse> responses = providerService.getAllProviders();
        return ResponseEntity.ok(responses);
    }

    /**
     * Update provider status
     *
     * @param npi the provider's NPI (10 digits)
     * @param request the status update request
     * @return ResponseEntity with updated provider response
     */
    @PutMapping("/{npi}/status")
    @Operation(summary = "Update provider status", description = "Updates the status of a specific provider")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Provider status updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProviderResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data or NPI format"),
            @ApiResponse(responseCode = "404", description = "Provider not found")
    })
    public ResponseEntity<ProviderResponse> updateProviderStatus(
            @PathVariable
            @Parameter(description = "National Provider Identifier (10 digits)", example = "1234567890")
            @Pattern(regexp = "^\\d{10}$", message = "NPI must be exactly 10 digits")
            String npi,
            @Valid @RequestBody UpdateProviderStatusRequest request) {
        log.info("PUT /api/providers/{}/status - Updating provider status to: {}", npi, request.getStatus());
        ProviderResponse response = providerService.updateProviderStatus(npi, request);
        return ResponseEntity.ok(response);
    }

    /**
     * Delete a provider
     *
     * @param npi the provider's NPI (10 digits)
     * @return ResponseEntity with no content
     */
    @DeleteMapping("/{npi}")
    @Operation(summary = "Delete a provider", description = "Deletes a specific provider from the registry")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Provider deleted successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid NPI format"),
            @ApiResponse(responseCode = "404", description = "Provider not found")
    })
    public ResponseEntity<Void> deleteProvider(
            @PathVariable
            @Parameter(description = "National Provider Identifier (10 digits)", example = "1234567890")
            @Pattern(regexp = "^\\d{10}$", message = "NPI must be exactly 10 digits")
            String npi) {
        log.info("DELETE /api/providers/{} - Deleting provider", npi);
        providerService.deleteProvider(npi);
        return ResponseEntity.noContent().build();
    }
}

