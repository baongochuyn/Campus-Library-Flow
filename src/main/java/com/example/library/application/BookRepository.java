package com.example.library.application;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.example.library.domain.Book;

public interface BookRepository {
    boolean existsByIsbn(String isbn);

    void save(Book book);

    Optional<Book> findById(UUID id);

    List<Book> findAll();

    void deleteById(UUID id);
}
