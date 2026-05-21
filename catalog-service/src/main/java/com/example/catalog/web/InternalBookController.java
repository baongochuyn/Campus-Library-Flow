package com.example.catalog.web;

import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.catalog.domain.Book;
import com.example.catalog.service.CatalogService;

import io.swagger.v3.oas.annotations.Hidden;

@RestController
@RequestMapping("/internal/books")
@Hidden
public class InternalBookController {
    private final CatalogService catalogService;

    public InternalBookController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping("/{bookId}/availability")
    public AvailabilityResponse availability(@PathVariable UUID bookId) {
        Book book = catalogService.findById(bookId);
        return new AvailabilityResponse(book.getStock() > 0, book.getStock());
    }

    @PutMapping("/{bookId}/decrement")
    public void decrement(@PathVariable UUID bookId) {
        catalogService.decrement(bookId);
    }

    @PutMapping("/{bookId}/increment")
    public void increment(@PathVariable UUID bookId) {
        catalogService.increment(bookId);
    }

    public record AvailabilityResponse(boolean available, int stock) {
    }
}