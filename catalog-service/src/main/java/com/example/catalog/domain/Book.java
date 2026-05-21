package com.example.catalog.domain;

import java.util.UUID;

public class Book {
    private UUID id;
    private String title;
    private String author;
    private String isbn;
    private int stock;

    public Book(UUID id, String title, String author, String isbn, int stock) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.stock = stock;
    }

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getStock() {
        return stock;
    }

    public void update(String title, String author, int stock) {
        this.title = title;
        this.author = author;
        this.stock = stock;
    }

    public void decrementStock() {
        if (stock <= 0) {
            throw new IllegalStateException("Book not available");
        }
        stock--;
    }

    public void incrementStock() {
        stock++;
    }
}
