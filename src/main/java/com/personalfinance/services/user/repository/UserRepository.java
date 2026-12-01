package com.personalfinance.services.user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.personalfinance.services.user.entity.AppUserEntity;

public interface UserRepository extends JpaRepository<AppUserEntity, Long> {
	Optional<AppUserEntity> findByEmail(String email);
	
	boolean existsByEmail(String email);
}
