package com.example.library.web.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

public record UpdateBookRequest(
    @NotBlank(message = "Le titre est obligatoire")
    String title,

    @NotBlank(message = "L'auteur est obligatoire")
    String author,

    @PositiveOrZero(message = "Le stock doit être positif ou nul")
    @Max(value = 1000, message = "Stock limité à 1000")
    int stock
) {}
