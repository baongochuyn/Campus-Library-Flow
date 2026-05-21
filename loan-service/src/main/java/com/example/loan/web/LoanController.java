package com.example.loan.web;

import static com.example.loan.web.LoanDtos.CreateLoanRequest;
import static com.example.loan.web.LoanDtos.LoanResponse;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.loan.domain.Loan;
import com.example.loan.service.LoanService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/loans")
@Tag(name = "Loans")
public class LoanController {
    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a loan")
    public LoanResponse create(@Valid @RequestBody CreateLoanRequest request) {
        return toResponse(loanService.create(request.bookId(), request.studentId()));
    }

    @PutMapping("/{loanId}/return")
    @Operation(summary = "Return a loan")
    public LoanResponse returnLoan(@PathVariable Long loanId) {
        return toResponse(loanService.returnLoan(loanId));
    }

    @GetMapping("/students/{studentId}")
    @Operation(summary = "Get loans by student")
    public List<LoanResponse> findByStudent(@PathVariable Long studentId) {
        return loanService.findByStudentId(studentId).stream().map(this::toResponse).toList();
    }

    private LoanResponse toResponse(Loan loan) {
        return new LoanResponse(loan.getId(), loan.getBookId(), loan.getStudentId(), loan.getLoanDate(), loan.getReturnDate());
    }
}
