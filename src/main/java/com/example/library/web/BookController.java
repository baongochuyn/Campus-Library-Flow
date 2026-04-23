package com.example.library.web;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.library.application.BookApplicationService;
import com.example.library.web.dto.BookResponse;
import com.example.library.web.dto.CreateBookRequest;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {
    private final BookApplicationService bookService;

    public BookController(BookApplicationService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookResponse create(
            @Valid @RequestBody CreateBookRequest request) {
        return bookService.create(request);
    }

    @GetMapping("/{id}")
    public BookResponse findById(@PathVariable UUID id) {
        return bookService.findById(id);
    }

    // @GetMapping
    // public Page<BookResponse> search(
    //         @RequestParam(required = false) String query,
    //         Pageable pageable) {
    //     return bookService.search(query, pageable);
    // }
}
