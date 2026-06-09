package com.cms.nppe.repository;

import com.cms.nppe.model.Provider;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.services.dynamodb.model.ResourceNotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Repository for Provider entity DynamoDB operations
 *
 * Provides CRUD operations for providers using DynamoDB Enhanced Client
 */
@Repository
@Slf4j
public class ProviderRepository {

    private final DynamoDbEnhancedClient dynamoDbEnhancedClient;
    private final String tableName;

    public ProviderRepository(DynamoDbEnhancedClient dynamoDbEnhancedClient,
                            @Value("${aws.dynamodb.table-name}") String tableName) {
        this.dynamoDbEnhancedClient = dynamoDbEnhancedClient;
        this.tableName = tableName;
    }

    /**
     * Save a new provider to DynamoDB
     *
     * @param provider the provider to save
     * @return the saved provider
     */
    public Provider save(Provider provider) {
        log.debug("Saving provider with NPI: {}", provider.getNpi());

        provider.prePersist();

        dynamoDbEnhancedClient.table(tableName, TableSchema.fromClass(Provider.class))
                .putItem(provider);

        log.info("Provider saved successfully with NPI: {}", provider.getNpi());
        return provider;
    }

    /**
     * Find a provider by NPI
     *
     * @param npi the provider's NPI
     * @return Optional containing the provider if found
     */
    public Optional<Provider> findByNpi(String npi) {
        log.debug("Finding provider with NPI: {}", npi);

        try {
            Provider provider = dynamoDbEnhancedClient.table(tableName, TableSchema.fromClass(Provider.class))
                    .getItem(Provider.builder().npi(npi).build());

            if (provider != null) {
                log.debug("Provider found with NPI: {}", npi);
                return Optional.of(provider);
            }

            log.debug("Provider not found with NPI: {}", npi);
            return Optional.empty();
        } catch (ResourceNotFoundException e) {
            log.warn("Table not found: {}", tableName);
            return Optional.empty();
        } catch (Exception e) {
            log.error("Error finding provider by NPI: {}", npi, e);
            return Optional.empty();
        }
    }

    /**
     * Get all providers from DynamoDB
     *
     * Note: For large datasets, consider implementing pagination
     *
     * @return list of all providers
     */
    public List<Provider> findAll() {
        log.debug("Retrieving all providers from table: {}", tableName);

        try {
            List<Provider> providers = new ArrayList<>();

            dynamoDbEnhancedClient.table(tableName, TableSchema.fromClass(Provider.class))
                    .scan()
                    .items()
                    .forEach(providers::add);

            log.info("Retrieved {} providers from database", providers.size());
            return providers;
        } catch (ResourceNotFoundException e) {
            log.warn("Table not found: {}", tableName);
            return new ArrayList<>();
        } catch (Exception e) {
            log.error("Error retrieving all providers", e);
            return new ArrayList<>();
        }
    }

    /**
     * Update an existing provider
     *
     * @param provider the provider to update
     * @return the updated provider
     */
    public Provider update(Provider provider) {
        log.debug("Updating provider with NPI: {}", provider.getNpi());

        provider.prePersist();

        // Check if provider exists before updating
        if (findByNpi(provider.getNpi()).isEmpty()) {
            log.warn("Provider not found for update with NPI: {}", provider.getNpi());
            return null;
        }

        dynamoDbEnhancedClient.table(tableName, TableSchema.fromClass(Provider.class))
                .updateItem(provider);

        log.info("Provider updated successfully with NPI: {}", provider.getNpi());
        return provider;
    }

    /**
     * Delete a provider by NPI
     *
     * @param npi the provider's NPI
     * @return true if deleted, false if not found
     */
    public boolean deleteByNpi(String npi) {
        log.debug("Deleting provider with NPI: {}", npi);

        // Check if provider exists before deleting
        Optional<Provider> provider = findByNpi(npi);
        if (provider.isEmpty()) {
            log.warn("Provider not found for deletion with NPI: {}", npi);
            return false;
        }

        dynamoDbEnhancedClient.table(tableName, TableSchema.fromClass(Provider.class))
                .deleteItem(provider.get());

        log.info("Provider deleted successfully with NPI: {}", npi);
        return true;
    }

    /**
     * Check if a provider exists by NPI
     *
     * @param npi the provider's NPI
     * @return true if exists, false otherwise
     */
    public boolean existsByNpi(String npi) {
        return findByNpi(npi).isPresent();
    }
}

