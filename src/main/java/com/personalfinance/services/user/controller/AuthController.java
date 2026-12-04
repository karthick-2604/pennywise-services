package com.personalfinance.services.user.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.personalfinance.services.user.dto.UserLoginRequestDTO;
import com.personalfinance.services.user.dto.UserRegistrationRequestDTO;
import com.personalfinance.services.user.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	private final AuthService authService;
	
	public AuthController(AuthService authService) {
		this.authService = authService;
	}

	@PostMapping("/register")
	public ResponseEntity<String> registerUser(@Valid @RequestBody UserRegistrationRequestDTO request) {
		String successMessage = authService.registerUser(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(successMessage);
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@Valid @RequestBody UserLoginRequestDTO request) {
		String successMessage = authService.login(request);
		return ResponseEntity.status(HttpStatus.OK).body(successMessage);
	}
}
