package com.personalfinance.services.user.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.personalfinance.services.exception.ApplicationException;
import com.personalfinance.services.exception.ErrorCode;
import com.personalfinance.services.user.dto.UserLoginRequestDTO;
import com.personalfinance.services.user.dto.UserRegistrationRequestDTO;
import com.personalfinance.services.user.entity.AppUserEntity;
import com.personalfinance.services.user.repository.UserRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class AuthService {
	private static final String REGISTRATION_SUCCESS = "Account created successfully";
	private static final String LOGIN_SUCCESS = "Login successful";
	
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final AuthenticationManager authenticationManager;
	
	public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.authenticationManager = authenticationManager;
	}
	
	@Transactional
	public String registerUser(UserRegistrationRequestDTO request) {
		if(userRepository.count() > 0) {
			throw new ApplicationException(ErrorCode.ACCOUNT_ALREADY_EXISTS);
		}
		
		if(userRepository.existsByEmail(request.getEmail())) {
			throw new ApplicationException(ErrorCode.EMAIL_ALREADY_EXISTS);
		}
		
		AppUserEntity entity = new AppUserEntity();
		entity.setFullName(request.getFullName());
		entity.setEmail(request.getEmail());
		entity.setPasswordHash(passwordEncoder.encode(request.getPassword()));
		entity.setEnabled(true);
		
		userRepository.save(entity);
		
//		Logic to trigger account creation email
		
		return REGISTRATION_SUCCESS;
	}
	
	public String login(UserLoginRequestDTO request) {
		authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
		);
		return LOGIN_SUCCESS;
	}
}
