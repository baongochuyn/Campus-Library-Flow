package com.example.library.infrastructure.persistence;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import com.example.library.application.BookRepository;
import com.example.library.domain.Book;

@Repository
public class BookRepositoryImpl implements BookRepository {
    private final SpringDataBookRepository repository;

    public BookRepositoryImpl(SpringDataBookRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean existsByIsbn(String isbn) {
        return repository.existsByIsbn(isbn);
    }

    @Override
    public void save(Book book) {
        repository.save(book);
    }

    @Override
    public Optional<Book> findById(UUID id) {
        return repository.findById(id);
    }

    @Override
    public List<Book> findAll() {
        return repository.findAll();
    }

    @Override
    public void deleteById(UUID id) {
        repository.deleteById(id);
    }
}
