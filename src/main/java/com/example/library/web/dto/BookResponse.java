package com.example.library.web.dto;

import java.time.Instant;
import java.util.UUID;

public record BookResponse(
    UUID   id,
    String title,
    String author,
    int    stock,
    Instant createdAt
) {}
