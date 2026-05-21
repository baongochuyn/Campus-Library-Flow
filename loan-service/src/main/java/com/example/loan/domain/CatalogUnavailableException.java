package com.example.loan.domain;

public class CatalogUnavailableException extends BusinessException {
    public CatalogUnavailableException(String message) {
        super(message);
    }
}
