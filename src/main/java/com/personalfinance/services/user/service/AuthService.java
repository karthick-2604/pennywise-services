package com.personalfinance.services.user.service;

import java.time.Instant;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.personalfinance.services.exception.ApplicationException;
import com.personalfinance.services.exception.ErrorCode;
import com.personalfinance.services.jwt.entity.RevokedTokenEntity;
import com.personalfinance.services.jwt.repository.RevokedTokenRepository;
import com.personalfinance.services.jwt.service.JwtService;
import com.personalfinance.services.user.dto.UserInfoDTO;
import com.personalfinance.services.user.dto.UserLoginRequestDTO;
import com.personalfinance.services.user.dto.UserLoginResponseDTO;
import com.personalfinance.services.user.dto.UserRegistrationRequestDTO;
import com.personalfinance.services.user.entity.AppUserEntity;
import com.personalfinance.services.user.repository.UserRepository;

@Service
public class AuthService {
	private static final String REGISTRATION_SUCCESS = "Account created successfully";
	
	private final UserRepository userRepository;
	private final RevokedTokenRepository revokedTokenRepository;
	private final PasswordEncoder passwordEncoder;
	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;
	
	public AuthService(UserRepository userRepository, 
			RevokedTokenRepository revokedTokenRepository,
			PasswordEncoder passwordEncoder, 
			AuthenticationManager authenticationManager,
			JwtService jwtService) {
		this.userRepository = userRepository;
		this.revokedTokenRepository = revokedTokenRepository;
		this.passwordEncoder = passwordEncoder;
		this.authenticationManager = authenticationManager;
		this.jwtService = jwtService;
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
	
	public UserLoginResponseDTO login(UserLoginRequestDTO request) {
		authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
		);
		String accessToken = jwtService.generateToken(request.getEmail());
		
		UserLoginResponseDTO response = new UserLoginResponseDTO();
		response.setTokenType("Bearer");
		response.setAccessToken(accessToken);
		response.setExpiresIn(jwtService.getExpiration() / 1000);
		response.setUser(new UserInfoDTO(request.getEmail()));
		
		return response;
	}
	
	@Transactional
	public void logout(Jwt jwt) {
		if(jwt.getId() == null || jwt.getExpiresAt() == null) {
			throw new ApplicationException(ErrorCode.INVALID_TOKEN);
		}
		
		RevokedTokenEntity entity = new RevokedTokenEntity();
		
		entity.setTokenId(jwt.getId());
		entity.setExpiresAt(jwt.getExpiresAt());
		entity.setRevokedAt(Instant.now());
		
		revokedTokenRepository.save(entity);
	}
}
