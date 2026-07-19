package com.jwt.example.services;

import java.time.Instant;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jwt.example.entities.RefreshToken;
import com.jwt.example.entities.User;
import com.jwt.example.repositories.RefreshTokenRepository;
import com.jwt.example.repositories.UserRepository;

@Service
public class RefreshTokenService {

	public long RefreshTokenValidity = 2 * 60 * 1000;

	@Autowired
	private RefreshTokenRepository refreshTokenRepository;

	@Autowired
	private UserRepository userRepository;

	public RefreshToken createRefreshToken(String username) {

		User user = userRepository.findByEmail(username).get();
		RefreshToken refreshToken2 = user.getRefreshToken();

		if (refreshToken2 == null) {
			refreshToken2 = RefreshToken.builder().refreshToken(UUID.randomUUID().toString())
					.expiry(Instant.now().plusMillis(RefreshTokenValidity))
					.user(userRepository.findByEmail(username).get()).build();
		} else {
			refreshToken2.setExpiry(Instant.now().plusMillis(RefreshTokenValidity));
		}

		
		user.setRefreshToken(refreshToken2);
		
//		save to database 
		refreshTokenRepository.save(refreshToken2);

		return refreshToken2;
	}

	public RefreshToken verifyRefreshToken(String refreshToken) {

		RefreshToken refreshTokenOb = refreshTokenRepository.findByRefreshToken(refreshToken)
				.orElseThrow(() -> new RuntimeException("Given Token doesn't exist in given db."));

		if (refreshTokenOb.getExpiry().compareTo(Instant.now()) < 0) {

			refreshTokenRepository.delete(refreshTokenOb);
			throw new RuntimeException("Refresh Token Expired...");
		}
		return refreshTokenOb;
	}

}
