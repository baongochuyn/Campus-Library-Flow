package com.example.loan.domain;

import java.time.LocalDate;
import java.util.UUID;

public class Loan {
    private Long id;
    private UUID bookId;
    private Long studentId;
    private LocalDate loanDate;
    private LocalDate returnDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UUID getBookId() {
        return bookId;
    }

    public void setBookId(UUID bookId) {
        this.bookId = bookId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public void setLoanDate(LocalDate loanDate) {
        this.loanDate = loanDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public void returnBook() {
        if (returnDate != null) {
            throw new IllegalStateException("Loan already returned");
        }
        returnDate = LocalDate.now();
    }
}
