package com.personalfinance.services.exception;

import org.springframework.http.HttpStatus;

public enum ErrorCode {
	ACCOUNT_ALREADY_EXISTS(HttpStatus.CONFLICT, "Account already exists. Cannot proceed!"),
	EMAIL_ALREADY_EXISTS(HttpStatus.CONFLICT, "Email already exists"),
	INVALID_TOKEN(HttpStatus.UNAUTHORIZED, "Invalid token");
	
	private final HttpStatus status;
	private final String message;
	
	ErrorCode(HttpStatus status, String message) {
		this.status = status;
		this.message = message;
	}

	public HttpStatus getStatus() {
		return status;
	}

	public String getMessage() {
		return message;
	}
}
