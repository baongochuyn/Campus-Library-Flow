package com.example.loan.web;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateLoanRequest(
    @NotNull UUID bookId, 
    @NotNull @Positive Long studentId) {
}
