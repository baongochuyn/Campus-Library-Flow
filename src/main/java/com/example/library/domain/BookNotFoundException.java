package com.example.library.domain;

import java.util.UUID;

public class BookNotFoundException extends BusinessException {
    public BookNotFoundException(UUID bookId) {
        super("Book not found: " + bookId);
    }
}
