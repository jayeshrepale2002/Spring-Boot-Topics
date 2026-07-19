package com.jwt.example.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jwt.example.entities.RefreshToken;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Integer> {
	
//	custom methods 
	
	Optional<RefreshToken> findByRefreshToken(String token);
}
