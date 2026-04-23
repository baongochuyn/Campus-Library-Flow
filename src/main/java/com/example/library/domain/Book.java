package com.example.library.domain;

import java.util.UUID;

public class Book {
    private final UUID   id;
    private       String title;
    private       String author;
    private       int    stock;
    private final String isbn;

    public Book(UUID id, String title, String author, int stock, String isbn) {
        if (stock < 0) throw new IllegalArgumentException("Stock négatif interdit");
        this.id     = id;
        this.title  = title;
        this.author = author;
        this.stock  = stock;
        this.isbn   = isbn;
    }

    // Méthode métier — encapsule la règle "un emprunt décrémente le stock"
    public void decrementStock() {
        if (this.stock <= 0) {
            throw new BookNotAvailableException(this.id);
        }
        this.stock--;
    }

    public void incrementStock() { this.stock++; }

    public void updateDetails(String title, String author, int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Stock négatif interdit");
        }
        this.title = title;
        this.author = author;
        this.stock = stock;
    }

    // Getters (pas de setters publics — encapsulation)
    public UUID   getId()     { return id;     }
    public int    getStock()  { return stock;  }
    public String getTitle()  { return title;  }
    public String getAuthor() { return author; }
    public String getIsbn()   { return isbn;   }
}
