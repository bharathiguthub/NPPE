package com.cms.nppe.exception;

/**
 * Exception thrown when attempting to create a provider with a duplicate NPI
 */
public class DuplicateProviderException extends RuntimeException {

    public DuplicateProviderException(String npi) {
        super("Provider already exists with NPI: " + npi);
    }

    public DuplicateProviderException(String message, Throwable cause) {
        super(message, cause);
    }
}

