package com.example.library.infrastructure.persistence;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.library.domain.Book;

public interface SpringDataBookRepository extends JpaRepository<Book, UUID> {
    boolean existsByIsbn(String isbn);
}
