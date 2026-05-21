package com.example.catalog.web;

import java.util.UUID;

public record BookResponse(
        UUID id,
        String title,
        String author,
        String isbn,
        int stock) {
}
