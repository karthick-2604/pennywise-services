package com.personalfinance.services.jwt.service;

import java.time.Instant;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.personalfinance.services.jwt.repository.RevokedTokenRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class RevokedTokenCleanupService {
	private final RevokedTokenRepository revokedTokenRepository;
	
	public RevokedTokenCleanupService(RevokedTokenRepository revokedTokenRepository) {
		this.revokedTokenRepository = revokedTokenRepository;
	}
	
	@Transactional
	@Scheduled(cron = "0 0 2 * * *") //Runs everyday @ 2:00AM
	public void deleteExpiredTokens() {
		int deletedRecordCount = revokedTokenRepository.deleteExpiredTokens(Instant.now());
		log.info("Deleted {} expired token records", deletedRecordCount);
	}
}
