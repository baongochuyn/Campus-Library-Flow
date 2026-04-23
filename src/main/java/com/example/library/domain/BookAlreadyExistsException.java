package com.example.library.domain;

public class BookAlreadyExistsException extends BusinessException {
    public BookAlreadyExistsException(String isbn) {
        super("Book already exists with ISBN: " + isbn);
    }
}
