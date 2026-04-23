package com.example.library.domain;

import java.util.UUID;

public class BookNotAvailableException extends BusinessException {
    public BookNotAvailableException(UUID bookId) {
        super("Book is not available: " + bookId);
    }
}
