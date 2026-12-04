package com.personalfinance.services.jwt.entity;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "revoked_token")
@Getter
@Setter
public class RevokedTokenEntity {
	@Id
	@Column(name = "token_id", nullable = false, length = 36)
	private String tokenId;
	
	@Column(name = "expires_at", nullable = false)
	private Instant expiresAt;
	
	@Column(name = "revoked_at", nullable = false, updatable = false)
	private Instant revokedAt;
}
