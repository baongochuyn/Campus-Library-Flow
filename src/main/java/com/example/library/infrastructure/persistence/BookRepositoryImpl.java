package com.example.library.infrastructure.persistence;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import com.example.library.application.BookRepository;
import com.example.library.domain.Book;

@Repository
public class BookRepositoryImpl implements BookRepository {
    private final Map<UUID, Book> booksById = new ConcurrentHashMap<>();

    @Override
    public boolean existsByIsbn(String isbn) {
        return booksById.values().stream().anyMatch(book -> book.getIsbn().equals(isbn));
    }

    @Override
    public void save(Book book) {
        booksById.put(book.getId(), book);
    }

    @Override
    public Optional<Book> findById(UUID id) {
        return Optional.ofNullable(booksById.get(id));
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(booksById.values());
    }

    @Override
    public void deleteById(UUID id) {
        booksById.remove(id);
    }
}
