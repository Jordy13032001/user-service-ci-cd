package com.cat.user.service.dto;

public record ErrorResponse(String message, String field) {

	public static ErrorResponse message(String message) {
		return new ErrorResponse(message, null);
	}

	public static ErrorResponse field(String field, String message) {
		return new ErrorResponse(message, field);
	}
}
