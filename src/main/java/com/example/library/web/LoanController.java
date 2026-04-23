package com.example.library.web;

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

import com.example.library.application.LoanApplicationService;
import com.example.library.web.dto.LoanInput;
import com.example.library.web.dto.LoanOutput;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/loans")
@Tag(name = "Loans", description = "Operations de gestion des prets")
public class LoanController {
	private final LoanApplicationService loanService;

	public LoanController(LoanApplicationService loanService) {
		this.loanService = loanService;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	@Operation(summary = "Creer un pret")
	public LoanOutput create(@Valid @RequestBody LoanInput input) {
		return loanService.create(input);
	}

	@PutMapping("/{loanId}/return")
	@Operation(summary = "Retourner un pret")
	public LoanOutput returnLoan(@PathVariable Long loanId) {
		return loanService.returnLoan(loanId);
	}

	@GetMapping("/students/{studentId}")
	@Operation(summary = "Consulter les prets d'un etudiant")
	public List<LoanOutput> findByStudentId(@PathVariable Long studentId) {
		return loanService.findByStudentId(studentId);
	}
}
