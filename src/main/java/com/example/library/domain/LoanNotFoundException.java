package com.example.library.domain;

public class LoanNotFoundException extends BusinessException {
    public LoanNotFoundException(Long loanId) {
        super("Loan not found: " + loanId);
    }
}
