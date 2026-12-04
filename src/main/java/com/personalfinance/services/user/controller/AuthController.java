package com.personalfinance.services.user.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.personalfinance.services.user.dto.UserLoginRequestDTO;
import com.personalfinance.services.user.dto.UserLoginResponseDTO;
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
	public ResponseEntity<UserLoginResponseDTO> login(@Valid @RequestBody UserLoginRequestDTO request) {
		UserLoginResponseDTO response = authService.login(request);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@PostMapping("/logout")
	public ResponseEntity<Void> logout(@AuthenticationPrincipal Jwt jwt) {
		authService.logout(jwt);
		return ResponseEntity.noContent().build();
	}
}
