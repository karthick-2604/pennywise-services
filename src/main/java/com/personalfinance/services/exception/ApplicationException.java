package com.personalfinance.services.exception;

import org.springframework.http.HttpStatus;

public class ApplicationException extends RuntimeException {
	private static final long serialVersionUID = 1L;
	private final HttpStatus status;
	
	public ApplicationException(String message, HttpStatus status) {
		super(message);
		this.status = status;
	}
	
	public ApplicationException(ErrorCode errorCode) {
		super(errorCode.getMessage());
		this.status = errorCode.getStatus();
	}
	
	public HttpStatus getStatus() {
		return status;
	}
}
