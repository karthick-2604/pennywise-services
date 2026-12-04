package com.personalfinance.services.config;

import java.util.Base64;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.core.DelegatingOAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidatorResult;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtValidators;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.validation.annotation.Validated;

import com.nimbusds.jose.jwk.source.ImmutableSecret;
import com.personalfinance.services.jwt.repository.RevokedTokenRepository;

import jakarta.annotation.PostConstruct;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Configuration
@ConfigurationProperties(prefix = "app.jwt")
@Validated
@Getter
@Setter
public class JwtConfig {
	@NotBlank
	private String issuer;
	
	@NotBlank
	private String secret;
	
	@Positive
	private long expiration;
	
	@Bean
	public JwtEncoder jwtEncoder() {
		return new NimbusJwtEncoder(
			new ImmutableSecret<>(getSigningKey())
		);
	}
	
	@Bean
	public JwtDecoder jwtDecoder(RevokedTokenRepository revokedTokenRepository) {
		NimbusJwtDecoder decoder = NimbusJwtDecoder
				.withSecretKey(getSigningKey())
				.macAlgorithm(MacAlgorithm.HS256)
				.build();
		
		OAuth2TokenValidator<Jwt> revokedTokenValidator = jwt -> {
		    String tokenId = jwt.getId();

		    if (tokenId == null || revokedTokenRepository.existsByTokenId(tokenId)) {
		        return OAuth2TokenValidatorResult.failure(
		            new OAuth2Error("invalid_token", "Token is invalid", null)
		        );
		    }

		    return OAuth2TokenValidatorResult.success();
		};
		
		decoder.setJwtValidator(
				new DelegatingOAuth2TokenValidator<>(
					JwtValidators.createDefaultWithIssuer(getIssuer()), 
					revokedTokenValidator
				)
		);
		
		return decoder;
	}
	
	public SecretKey getSigningKey() {
		byte[] keyBytes = getSecretBytes();
		
		if(keyBytes.length < 32) {
			throw new IllegalStateException("JWT secret must contain at least 32 bytes");
		}
		
		return new SecretKeySpec(keyBytes, "HmacSHA256");
	}
	
	public byte[] getSecretBytes() {
		return Base64.getDecoder().decode(secret);
	}
	
	@PostConstruct
	public void validateJwtConfiguration() {
	    byte[] keyBytes;

	    try {
	        keyBytes = Base64.getDecoder().decode(secret);
	    } catch (IllegalArgumentException e) {
	        throw new IllegalStateException(
	            "JWT secret must be a valid Base64 value"
	        );
	    }

	    if (keyBytes.length < 32) {
	        throw new IllegalStateException(
	            "JWT secret must contain at least 32 bytes"
	        );
	    }
	}
}
