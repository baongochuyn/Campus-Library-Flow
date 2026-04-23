package com.example.library.application;

import java.time.Instant;

import org.springframework.stereotype.Component;

import com.example.library.domain.Book;
import com.example.library.web.dto.BookResponse;

@Component
public class BookMapper {
    public BookResponse toResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getStock(),
                Instant.now());
    }
}
