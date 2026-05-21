package com.example.catalog.web;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public final class BookRequests {
    private BookRequests() {
    }

    public record CreateBookRequest(
            @NotBlank String title,
            @NotBlank String author,
            @NotBlank String isbn,
            @Min(0) @Max(1000) int stock) {
    }

    public record UpdateBookRequest(
            @NotBlank String title,
            @NotBlank String author,
            @Min(0) @Max(1000) int stock) {
    }
}
