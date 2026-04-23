package com.example.library.web;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.library.domain.BookAlreadyExistsException;
import com.example.library.domain.BookNotAvailableException;
import com.example.library.domain.BookNotFoundException;
import com.example.library.domain.BusinessException;
import com.example.library.domain.LoanNotFoundException;

@RestControllerAdvice
public class ApiExceptionHandler {

	@ExceptionHandler(BookNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ProblemDetail handleNotFound(BookNotFoundException ex) {
		ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
		pd.setTitle("Livre introuvable");
		pd.setDetail(ex.getMessage());
		return pd;
	}

	@ExceptionHandler(BookNotAvailableException.class)
	@ResponseStatus(HttpStatus.CONFLICT)
	public ProblemDetail handleNotAvailable(BookNotAvailableException ex) {
		ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.CONFLICT);
		pd.setTitle("Livre indisponible");
		pd.setDetail("Le livre demande n'a plus de stock disponible.");
		return pd;
	}

	@ExceptionHandler(BookAlreadyExistsException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ProblemDetail handleAlreadyExists(BookAlreadyExistsException ex) {
		ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
		pd.setTitle("Livre deja enregistre");
		pd.setDetail(ex.getMessage());
		return pd;
	}

	@ExceptionHandler(LoanNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ProblemDetail handleLoanNotFound(LoanNotFoundException ex) {
		ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
		pd.setTitle("Pret introuvable");
		pd.setDetail(ex.getMessage());
		return pd;
	}

	@ExceptionHandler(IllegalArgumentException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ProblemDetail handleIllegalArgument(IllegalArgumentException ex) {
		ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
		pd.setTitle("Donnees invalides");
		pd.setDetail(ex.getMessage());
		return pd;
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ProblemDetail handleValidation(MethodArgumentNotValidException ex) {
		ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
		pd.setTitle("Donnees invalides");
		Map<String, String> errors = new LinkedHashMap<>();
		ex.getBindingResult().getFieldErrors()
				.forEach(fe -> errors.put(fe.getField(), fe.getDefaultMessage()));
		pd.setProperty("errors", errors);
		return pd;
	}

	@ExceptionHandler(BusinessException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ProblemDetail handleBusinessException(BusinessException ex) {
		ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
		pd.setTitle("Erreur metier");
		pd.setDetail(ex.getMessage());
		return pd;
	}
}

