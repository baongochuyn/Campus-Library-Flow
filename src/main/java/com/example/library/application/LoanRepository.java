package com.example.library.application;

import java.util.List;
import java.util.Optional;

import com.example.library.domain.Loan;

public interface LoanRepository {
    Loan save(Loan loan);

    Optional<Loan> findById(Long id);

    List<Loan> findByStudentId(Long studentId);
}
