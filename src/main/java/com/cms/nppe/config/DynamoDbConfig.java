package com.cms.nppe.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;

/**
 * DynamoDB Configuration for Provider Registry
 *
 * Configures DynamoDB Enhanced Client using DefaultCredentialsProvider.
 * Credentials are resolved from:
 * - Environment variables
 * - System properties
 * - AWS credential profiles
 * - IAM roles (when running on EC2/ECS)
 *
 * No hardcoded credentials are used.
 */
@Configuration
@Slf4j
public class DynamoDbConfig {

    @Value("${aws.dynamodb.region:us-east-2}")
    private String awsRegion;

    @Value("${aws.dynamodb.table-name:Provider}")
    private String tableName;

    /**
     * Create DynamoDbClient bean
     *
     * Uses DefaultCredentialsProvider which automatically resolves credentials
     * from the environment without requiring explicit configuration.
     *
     * @return DynamoDbClient instance
     */
    @Bean
    public DynamoDbClient dynamoDbClient() {
        log.info("Initializing DynamoDB Client for region: {}", awsRegion);

        DynamoDbClient client = DynamoDbClient.builder()
                .region(Region.of(awsRegion))
                .credentialsProvider(DefaultCredentialsProvider.create())
                .build();

        log.info("DynamoDB Client initialized successfully");
        return client;
    }

    /**
     * Create DynamoDbEnhancedClient bean
     *
     * The Enhanced Client provides a high-level API for working with DynamoDB,
     * including support for entity/table mapping and simplified data operations.
     *
     * @param dynamoDbClient the DynamoDB client
     * @return DynamoDbEnhancedClient instance
     */
    @Bean
    public DynamoDbEnhancedClient dynamoDbEnhancedClient(DynamoDbClient dynamoDbClient) {
        log.info("Initializing DynamoDB Enhanced Client for table: {}", tableName);

        DynamoDbEnhancedClient enhancedClient = DynamoDbEnhancedClient.builder()
                .dynamoDbClient(dynamoDbClient)
                .build();

        log.info("DynamoDB Enhanced Client initialized successfully");
        return enhancedClient;
    }

    /**
     * Get the configured DynamoDB table name
     *
     * @return the table name
     */
    public String getTableName() {
        return tableName;
    }

    /**
     * Get the configured AWS region
     *
     * @return the AWS region
     */
    public String getAwsRegion() {
        return awsRegion;
    }
}

