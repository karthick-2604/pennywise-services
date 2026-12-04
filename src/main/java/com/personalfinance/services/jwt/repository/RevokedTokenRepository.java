package com.personalfinance.services.jwt.repository;

import java.time.Instant;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.personalfinance.services.jwt.entity.RevokedTokenEntity;

public interface RevokedTokenRepository extends JpaRepository<RevokedTokenEntity, String> {
	boolean existsByTokenId(String tokenId);
	
	@Modifying
	@Query("""
			DELETE FROM RevokedTokenEntity r
			WHERE r.expiresAt <= :now
			""")
	int deleteExpiredTokens(@Param("now") Instant now);
}
