package com.cat.user.service.exception;

public class DuplicateEmailException extends RuntimeException {

	public DuplicateEmailException() {
		super("usuario existente");
	}
}
