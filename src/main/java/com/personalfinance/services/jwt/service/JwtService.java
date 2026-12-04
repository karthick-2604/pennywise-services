package com.personalfinance.services.jwt.service;

import java.time.Instant;
import java.util.UUID;

import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import com.personalfinance.services.config.JwtConfig;

@Service
public class JwtService {
	private final JwtConfig jwtConfig;
	private final JwtEncoder jwtEncoder;
	
	public JwtService(JwtEncoder jwtEncoder,JwtConfig jwtConfig) {
		this.jwtEncoder = jwtEncoder;
		this.jwtConfig = jwtConfig;
	}
	
	public String generateToken(String email) {
		Instant now = Instant.now();
		Instant expiry = now.plusMillis(jwtConfig.getExpiration());
		
		JwtClaimsSet claims = JwtClaimsSet.builder()
				.issuer(jwtConfig.getIssuer())
				.subject(email)
				.issuedAt(now)
				.expiresAt(expiry)
				.id(UUID.randomUUID().toString())
				.build();
		
		JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
		
		return jwtEncoder
				.encode(JwtEncoderParameters.from(header, claims))
				.getTokenValue();
	}
	
	public long getExpiration() {
		return jwtConfig.getExpiration();
	}
}
