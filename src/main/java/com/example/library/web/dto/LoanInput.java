package com.example.library.web.dto;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;

public class LoanInput {
    @NotNull(message = "Le bookId est obligatoire")
    private UUID bookId;

    @NotNull(message = "Le studentId est obligatoire")
    private Long studentId;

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
}
