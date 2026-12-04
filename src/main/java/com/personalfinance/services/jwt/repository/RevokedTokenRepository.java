package com.personalfinance.services.jwt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.personalfinance.services.jwt.entity.RevokedTokenEntity;

public interface RevokedTokenRepository extends JpaRepository<RevokedTokenEntity, String> {
	boolean existsByTokenId(String tokenId);
}
