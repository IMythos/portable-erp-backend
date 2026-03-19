package com.poglotech.poglotech_erp.shared.exception;

public class ConflictException extends BusinessException {

    public ConflictException(String resource, String field, Object value) {
        super("CONFLICT", String.format("%s already exists with %s: '%s'", resource, field, value));
    }
}
