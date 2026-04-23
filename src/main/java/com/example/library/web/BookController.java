package com.example.library.web;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.library.application.BookApplicationService;
import com.example.library.web.dto.BookResponse;
import com.example.library.web.dto.CreateBookRequest;
import com.example.library.web.dto.UpdateBookRequest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/books")
@Tag(name = "Books", description = "Operations de gestion des livres")
public class BookController {
    private final BookApplicationService bookService;

    public BookController(BookApplicationService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Creer un livre")
    public BookResponse create(
            @Valid @RequestBody CreateBookRequest request) {
        return bookService.create(request);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Trouver un livre par identifiant")
    public BookResponse findById(@PathVariable UUID id) {
        return bookService.findById(id);
    }

    @GetMapping
    @Operation(summary = "Lister tous les livres")
    public List<BookResponse> findAll() {
        return bookService.findAll();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre a jour un livre")
    public BookResponse update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateBookRequest request) {
        return bookService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un livre")
    public void delete(@PathVariable UUID id) {
        bookService.delete(id);
    }
}
