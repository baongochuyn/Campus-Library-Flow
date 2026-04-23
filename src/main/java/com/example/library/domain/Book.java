package com.example.library.domain;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "books")
public class Book {
    @Id
    private UUID id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(nullable = false)
    private int stock;

    @Column(nullable = false, unique = true)
    private String isbn;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    protected Book() {
        // JPA constructor
    }

    public Book(UUID id, String title, String author, int stock, String isbn) {
        if (stock < 0) throw new IllegalArgumentException("Stock négatif interdit");
        this.id     = id;
        this.title  = title;
        this.author = author;
        this.stock  = stock;
        this.isbn   = isbn;
    }

    @PrePersist
    void onCreate() {
        if (createdAt == null) {
            createdAt = Instant.now();
        }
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
    public Instant getCreatedAt() { return createdAt; }
}
