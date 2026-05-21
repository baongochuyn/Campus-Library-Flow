package com.example.loan.web;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.validation.constraints.NotNull;

public final class LoanDtos {
    private LoanDtos() {
    }

    public record CreateLoanRequest(@NotNull UUID bookId, @NotNull Long studentId) {
    }

    public record LoanResponse(Long id, UUID bookId, Long studentId, LocalDate loanDate, LocalDate returnDate) {
    }
}
