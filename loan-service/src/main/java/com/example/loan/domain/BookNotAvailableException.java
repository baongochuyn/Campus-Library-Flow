package com.example.loan.domain;

public class BookNotAvailableException extends BusinessException {
    public BookNotAvailableException(String message) {
        super(message);
    }
}
