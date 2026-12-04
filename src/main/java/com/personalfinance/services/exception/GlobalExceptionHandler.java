package com.personalfinance.services.exception;

import java.util.stream.Collectors;

import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import lombok.extern.slf4j.Slf4j;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
	private static final String UNEXPECTED_APPLICATION_ERROR = "An unexpected application error occurred";
	private static final String UNEXPECTED_DATABASE_ERROR = "An unexpected database error occurred";
	private static final String LOGIN_ERROR = "Invalid email or password";
	
	@ExceptionHandler(ApplicationException.class)
	public ResponseEntity<String> handleApplicationException(ApplicationException e) {
		return ResponseEntity.status(e.getStatus()).body(e.getMessage());
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> handleGenericException(Exception e) {
		log.error(UNEXPECTED_APPLICATION_ERROR, e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(UNEXPECTED_APPLICATION_ERROR);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<String> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
		String errors = e.getBindingResult()
		        .getFieldErrors()
		        .stream()
		        .map(error -> error.getDefaultMessage())
		        .collect(Collectors.joining(", "));
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
	}
	
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<String> handleDataIntegrityViolationException(
	        DataIntegrityViolationException e) {

	    Throwable cause = e;

	    while (cause != null) {

	        if (cause instanceof ConstraintViolationException constraintException) {

	            String constraintName = constraintException.getConstraintName();

	            if ("uk_app_user_single_account".equalsIgnoreCase(constraintName)) {
	                return ResponseEntity
	                        .status(ErrorCode.ACCOUNT_ALREADY_EXISTS.getStatus())
	                        .body(ErrorCode.ACCOUNT_ALREADY_EXISTS.getMessage());
	            }

	            if ("email".equalsIgnoreCase(constraintName)) {
	                return ResponseEntity
	                        .status(ErrorCode.EMAIL_ALREADY_EXISTS.getStatus())
	                        .body(ErrorCode.EMAIL_ALREADY_EXISTS.getMessage());
	            }
	        }

	        cause = cause.getCause();
	    }

	    // Unknown database constraint violation
	    log.error(UNEXPECTED_DATABASE_ERROR, e);
	    return ResponseEntity
	            .status(HttpStatus.INTERNAL_SERVER_ERROR)
	            .body(UNEXPECTED_DATABASE_ERROR);
	}
	
	@ExceptionHandler(AuthenticationException.class)
	public ResponseEntity<String> handleBadCredentialsException(AuthenticationException e) {
		return ResponseEntity
	            .status(HttpStatus.UNAUTHORIZED)
	            .body(LOGIN_ERROR);
	}
}
