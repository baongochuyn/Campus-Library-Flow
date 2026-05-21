package com.example.loan.service;

import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.example.loan.domain.BookNotAvailableException;
import com.example.loan.domain.BookNotFoundException;
import com.example.loan.domain.CatalogUnavailableException;
import com.example.loan.domain.BusinessException;
import com.example.loan.domain.Loan;
import feign.FeignException;

@Service
public class LoanService {
    private final ConcurrentHashMap<Long, Loan> loans = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);
    private final CatalogClient catalogClient;

    public LoanService(CatalogClient catalogClient) {
        this.catalogClient = catalogClient;
    }

    public Loan create(java.util.UUID bookId, Long studentId) {
        CatalogClient.AvailabilityResponse availability;
        try {
            availability = catalogClient.getAvailability(bookId);
        } catch (FeignException.NotFound e) {
            throw new BookNotFoundException("Livre introuvable: " + bookId);
        } catch (FeignException e) {
            throw new CatalogUnavailableException("Erreur lors de la vérification du catalogue");
        }

        if (availability == null) {
            throw new BookNotFoundException("Livre introuvable: " + bookId);
        }

        if (!availability.available()) {
            throw new BookNotAvailableException("Livre non disponible");
        }

        try {
            catalogClient.decrement(bookId);
        } catch (FeignException e) {
            throw new CatalogUnavailableException("Erreur lors de la mise à jour du stock");
        }

        // créer le prêt localement
        Loan loan = new Loan();
        loan.setId(nextId.getAndIncrement());
        loan.setBookId(bookId);
        loan.setStudentId(studentId);
        loan.setLoanDate(LocalDate.now());
        loans.put(loan.getId(), loan);
        return loan;
    }

    public Loan returnLoan(Long id) {
        Loan loan = loans.get(id);
        if (loan == null) {
            throw new IllegalArgumentException("Loan not found: " + id);
        }
        loan.returnBook();
        catalogClient.increment(loan.getBookId());
        return loan;
    }

    public List<Loan> findByStudentId(Long studentId) {
        return loans.values().stream().filter(l -> l.getStudentId().equals(studentId)).toList();
    }
}
