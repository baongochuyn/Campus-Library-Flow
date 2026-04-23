package com.example.library.application;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.library.domain.Book;
import com.example.library.domain.BookNotFoundException;
import com.example.library.domain.Loan;
import com.example.library.domain.LoanNotFoundException;
import com.example.library.web.dto.LoanInput;
import com.example.library.web.dto.LoanOutput;

@Service
public class LoanApplicationService {
	private final BookRepository bookRepository;
	private final LoanRepository loanRepository;

	public LoanApplicationService(BookRepository bookRepository, LoanRepository loanRepository) {
		this.bookRepository = bookRepository;
		this.loanRepository = loanRepository;
	}

	public LoanOutput create(LoanInput input) {
		UUID bookId = input.getBookId();
		Book book = bookRepository.findById(bookId)
				.orElseThrow(() -> new BookNotFoundException(bookId));

		book.decrementStock();
		bookRepository.save(book);

		Loan loan = new Loan();
		loan.setBookId(input.getBookId());
		loan.setStudentId(input.getStudentId());
		loan.setLoanDate(LocalDate.now());

		return toOutput(loanRepository.save(loan));
	}

	public LoanOutput returnLoan(Long loanId) {
		Loan loan = loanRepository.findById(loanId)
				.orElseThrow(() -> new LoanNotFoundException(loanId));

		loan.returnBook();
		Loan updatedLoan = loanRepository.save(loan);

		Book book = bookRepository.findById(updatedLoan.getBookId())
				.orElseThrow(() -> new BookNotFoundException(updatedLoan.getBookId()));
		book.incrementStock();
		bookRepository.save(book);

		return toOutput(updatedLoan);
	}

	public List<LoanOutput> findByStudentId(Long studentId) {
		return loanRepository.findByStudentId(studentId)
				.stream()
				.map(this::toOutput)
				.toList();
	}

	private LoanOutput toOutput(Loan loan) {
		LoanOutput output = new LoanOutput();
		output.setId(loan.getId());
		output.setBookId(loan.getBookId());
		output.setStudentId(loan.getStudentId());
		output.setLoanDate(loan.getLoanDate());
		output.setReturnDate(loan.getReturnDate());
		return output;
	}
}
