package com.example.catalog.web;

import static com.example.catalog.web.BookRequests.CreateBookRequest;
import static com.example.catalog.web.BookRequests.UpdateBookRequest;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.catalog.domain.Book;
import com.example.catalog.service.CatalogService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/books")
@Tag(name = "Catalog")
public class BookController {
    private final CatalogService catalogService;

    public BookController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a book")
    public BookResponse create(@Valid @RequestBody CreateBookRequest request) {
        return toResponse(catalogService.create(request.title(), request.author(), request.isbn(), request.stock()));
    }

    @GetMapping
    @Operation(summary = "Get all books")
    public List<BookResponse> findAll() {
        return catalogService.findAll().stream().map(this::toResponse).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get book by ID")
    public BookResponse findById(@PathVariable UUID id) {
        return toResponse(catalogService.findById(id));
    }

    @GetMapping("/{id}/availability")
    @Operation(summary = "Check book availability")
    public AvailabilityResponse availability(@PathVariable UUID id) {
        Book book = catalogService.findById(id);
        return new AvailabilityResponse(book.getStock() > 0, book.getStock());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a book")
    public BookResponse update(@PathVariable UUID id, @Valid @RequestBody UpdateBookRequest request) {
        return toResponse(catalogService.update(id, request.title(), request.author(), request.stock()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a book")
    public void delete(@PathVariable UUID id) {
        catalogService.delete(id);
    }

    @PutMapping("/{id}/decrement")
    @Operation(summary = "Decrement stock (called by loan-service)")
    public BookResponse decrement(@PathVariable UUID id) {
        return toResponse(catalogService.decrement(id));
    }

    @PutMapping("/{id}/increment")
    @Operation(summary = "Increment stock (called by loan-service)")
    public BookResponse increment(@PathVariable UUID id) {
        return toResponse(catalogService.increment(id));
    }

    private BookResponse toResponse(Book book) {
        return new BookResponse(book.getId(), book.getTitle(), book.getAuthor(), book.getIsbn(), book.getStock());
    }

    public record AvailabilityResponse(boolean available, int stock) {
    }
}
