package com.cms.nppe.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;

import java.time.LocalDateTime;

/**
 * Provider entity for DynamoDB storage
 *
 * Table: providers
 * Partition Key: npi
 *
 * Represents healthcare provider information
 */
@DynamoDbBean
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Provider {

    /**
     * National Provider Identifier (10 digits)
     * Partition key for DynamoDB
     */
    private String npi;

    /**
     * Full name of the provider
     */
    private String providerName;

    /**
     * Type of provider (Individual, Organization, etc.)
     */
    private String providerType;

    /**
     * Healthcare provider taxonomy code
     */
    private String taxonomy;

    /**
     * State abbreviation (2 characters)
     */
    private String state;

    /**
     * Email address
     */
    private String email;

    /**
     * Phone number (10 digits)
     */
    private String phoneNumber;

    /**
     * Provider status (ACTIVE, INACTIVE, PENDING)
     */
    private String status;

    /**
     * When the provider record was created
     */
    private LocalDateTime createdAt;

    /**
     * When the provider record was last updated
     */
    private LocalDateTime updatedAt;

    /**
     * Get the partition key (NPI) for DynamoDB
     *
     * @return the NPI
     */
    @DynamoDbPartitionKey
    public String getNpi() {
        return npi;
    }

    /**
     * Pre-save hook to set timestamps
     */
    public void prePersist() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
        updatedAt = LocalDateTime.now();
    }
}

