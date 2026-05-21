package com.example.catalog.service;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

import com.example.catalog.domain.Book;

@Service
public class CatalogService {
    private final ConcurrentHashMap<UUID, Book> books = new ConcurrentHashMap<>();

    public Book create(String title, String author, String isbn, int stock) {
        UUID id = UUID.randomUUID();
        Book book = new Book(id, title, author, isbn, stock);
        books.put(id, book);
        return book;
    }

    public List<Book> findAll() {
        return books.values().stream().toList();
    }

    public Book findById(UUID id) {
        Book book = books.get(id);
        if (book == null) {
            throw new IllegalArgumentException("Book not found: " + id);
        }
        return book;
    }

    public Book update(UUID id, String title, String author, int stock) {
        Book book = findById(id);
        book.update(title, author, stock);
        return book;
    }

    public void delete(UUID id) {
        if (books.remove(id) == null) {
            throw new IllegalArgumentException("Book not found: " + id);
        }
    }

    public Book decrement(UUID id) {
        Book book = findById(id);
        book.decrementStock();
        return book;
    }

    public Book increment(UUID id) {
        Book book = findById(id);
        book.incrementStock();
        return book;
    }
}
