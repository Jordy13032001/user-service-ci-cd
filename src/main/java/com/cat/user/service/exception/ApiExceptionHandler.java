package com.cat.user.service.exception;

import com.cat.user.service.dto.ErrorResponse;
import java.util.Comparator;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

	@ExceptionHandler(DuplicateEmailException.class)
	public ResponseEntity<ErrorResponse> handleDuplicateEmail(DuplicateEmailException exception) {
		return ResponseEntity.badRequest().body(ErrorResponse.message(exception.getMessage()));
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException exception) {
		return exception.getBindingResult().getFieldErrors().stream()
				.min(Comparator.comparing(error -> error.getField()))
				.map(error -> ResponseEntity.badRequest().body(ErrorResponse.field(
						error.getField(),
						error.getDefaultMessage() == null ? "Invalid value" : error.getDefaultMessage())))
				.orElseGet(() -> ResponseEntity.badRequest().body(ErrorResponse.message("Request validation failed")));
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleUnexpected(Exception exception) {
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(ErrorResponse.message("Unexpected error"));
	}
}
