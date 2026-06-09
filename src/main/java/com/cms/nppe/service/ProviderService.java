package com.cms.nppe.service;

import com.cms.nppe.dto.CreateProviderRequest;
import com.cms.nppe.dto.ProviderResponse;
import com.cms.nppe.dto.UpdateProviderStatusRequest;
import com.cms.nppe.exception.DuplicateProviderException;
import com.cms.nppe.exception.ProviderNotFoundException;
import com.cms.nppe.model.Provider;
import com.cms.nppe.repository.ProviderRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service layer for provider management business logic
 *
 * Handles provider operations including creation, retrieval, update, and deletion
 */
@Service
@Slf4j
public class ProviderService {

    private final ProviderRepository providerRepository;

    public ProviderService(ProviderRepository providerRepository) {
        this.providerRepository = providerRepository;
    }

    /**
     * Create a new provider
     *
     * @param request the provider creation request
     * @return the created provider response
     * @throws DuplicateProviderException if provider with same NPI already exists
     */
    public ProviderResponse createProvider(CreateProviderRequest request) {
        log.info("Creating new provider with NPI: {}", request.getNpi());

        // Check for duplicate provider
        if (providerRepository.existsByNpi(request.getNpi())) {
            log.warn("Attempt to create duplicate provider with NPI: {}", request.getNpi());
            throw new DuplicateProviderException(request.getNpi());
        }

        // Create provider entity
        Provider provider = Provider.builder()
                .npi(request.getNpi())
                .providerName(request.getProviderName())
                .providerType(request.getProviderType())
                .taxonomy(request.getTaxonomy())
                .state(request.getState())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .status(request.getStatus())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        // Save to repository
        Provider savedProvider = providerRepository.save(provider);
        log.info("Provider created successfully with NPI: {}", savedProvider.getNpi());

        return mapToResponse(savedProvider);
    }

    /**
     * Get a provider by NPI
     *
     * @param npi the provider's NPI
     * @return the provider response
     * @throws ProviderNotFoundException if provider not found
     */
    public ProviderResponse getProviderByNpi(String npi) {
        log.debug("Retrieving provider with NPI: {}", npi);

        Provider provider = providerRepository.findByNpi(npi)
                .orElseThrow(() -> {
                    log.warn("Provider not found with NPI: {}", npi);
                    return new ProviderNotFoundException(npi);
                });

        return mapToResponse(provider);
    }

    /**
     * Get all providers
     *
     * @return list of provider responses
     */
    public List<ProviderResponse> getAllProviders() {
        log.debug("Retrieving all providers");

        List<Provider> providers = providerRepository.findAll();
        log.info("Retrieved {} providers", providers.size());

        return providers.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Update provider status
     *
     * @param npi the provider's NPI
     * @param request the status update request
     * @return the updated provider response
     * @throws ProviderNotFoundException if provider not found
     */
    public ProviderResponse updateProviderStatus(String npi, UpdateProviderStatusRequest request) {
        log.info("Updating provider status for NPI: {} to {}", npi, request.getStatus());

        // Get existing provider
        Provider existingProvider = providerRepository.findByNpi(npi)
                .orElseThrow(() -> {
                    log.warn("Provider not found for status update with NPI: {}", npi);
                    return new ProviderNotFoundException(npi);
                });

        // Update status
        existingProvider.setStatus(request.getStatus());
        existingProvider.setUpdatedAt(LocalDateTime.now());

        // Save updated provider
        Provider updatedProvider = providerRepository.update(existingProvider);
        log.info("Provider status updated successfully for NPI: {}", npi);

        return mapToResponse(updatedProvider);
    }

    /**
     * Delete a provider by NPI
     *
     * @param npi the provider's NPI
     * @throws ProviderNotFoundException if provider not found
     */
    public void deleteProvider(String npi) {
        log.info("Deleting provider with NPI: {}", npi);

        boolean deleted = providerRepository.deleteByNpi(npi);
        if (!deleted) {
            log.warn("Provider not found for deletion with NPI: {}", npi);
            throw new ProviderNotFoundException(npi);
        }

        log.info("Provider deleted successfully with NPI: {}", npi);
    }

    /**
     * Map Provider entity to ProviderResponse DTO
     *
     * @param provider the provider entity
     * @return the provider response DTO
     */
    private ProviderResponse mapToResponse(Provider provider) {
        return ProviderResponse.builder()
                .npi(provider.getNpi())
                .providerName(provider.getProviderName())
                .providerType(provider.getProviderType())
                .taxonomy(provider.getTaxonomy())
                .state(provider.getState())
                .email(provider.getEmail())
                .phoneNumber(provider.getPhoneNumber())
                .status(provider.getStatus())
                .createdAt(provider.getCreatedAt())
                .updatedAt(provider.getUpdatedAt())
                .build();
    }
}

