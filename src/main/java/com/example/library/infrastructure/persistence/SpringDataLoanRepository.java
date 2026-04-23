package com.example.library.infrastructure.persistence;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.library.domain.Loan;

public interface SpringDataLoanRepository extends JpaRepository<Loan, Long> {
    List<Loan> findByStudentId(Long studentId);
}
