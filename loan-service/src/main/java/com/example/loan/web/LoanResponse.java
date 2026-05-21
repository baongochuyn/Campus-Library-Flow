package com.example.loan.web;

import java.time.LocalDate;
import java.util.UUID;

public record LoanResponse(
    Long id,
    UUID bookId,
    Long studentId, 
    LocalDate loanDate, 
    LocalDate returnDate) {
}
