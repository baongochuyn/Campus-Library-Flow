package com.example.library.infrastructure.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.library.application.LoanRepository;
import com.example.library.domain.Loan;

@Repository
public class LoanRepositoryImpl implements LoanRepository {
    private final SpringDataLoanRepository repository;

    public LoanRepositoryImpl(SpringDataLoanRepository repository) {
        this.repository = repository;
    }

    @Override
    public Loan save(Loan loan) {
        return repository.save(loan);
    }

    @Override
    public Optional<Loan> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Loan> findByStudentId(Long studentId) {
        return repository.findByStudentId(studentId);
    }
}
