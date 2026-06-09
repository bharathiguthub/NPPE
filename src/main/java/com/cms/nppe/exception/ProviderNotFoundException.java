package com.cms.nppe.exception;

/**
 * Exception thrown when a provider is not found in DynamoDB
 */
public class ProviderNotFoundException extends RuntimeException {

    public ProviderNotFoundException(String npi) {
        super("Provider not found with NPI: " + npi);
    }

    public ProviderNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}

