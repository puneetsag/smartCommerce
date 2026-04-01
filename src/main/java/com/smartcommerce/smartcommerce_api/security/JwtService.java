package com.smartcommerce.smartcommerce_api.security;

import java.security.Key;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.smartcommerce.smartcommerce_api.entity.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class JwtService {

	private final Key key;

	private final Long accessTokenExpiration;

	public JwtService(
				@Value( "${jwt.secret}" ) String secret,
				@Value( "${jwt.access-token-expiration}" ) Long accessTokenExpiration
			) {
		this.key = Keys.hmacShaKeyFor(secret.getBytes());
		this.accessTokenExpiration = accessTokenExpiration;
	}

	// GENERATE Token
	public String generateAccessToken( User user ) {

		log.info("Generating access token for user : {}", user.getEmail());

		return Jwts.builder()
				.setSubject(user.getEmail())
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + accessTokenExpiration))
				.claim("type", "access")
				.claim("userId", user.getId())
				.claim("role", user.getRole().name())
				.signWith(key)
				.compact();
	}

	// Extract Claims
	public Claims extractClaims(String token) {
	    try {
	        return Jwts.parserBuilder()
	                .setSigningKey(key)
	                .build()
	                .parseClaimsJws(token)
	                .getBody();
	    } catch (io.jsonwebtoken.JwtException e) {
	        log.error("Invalid JWT token: {}", e.getMessage());
	        throw e;
	    }
	}

	// Extract Email
	public String extractEmail( String token ) {
		return extractClaims(token).getSubject();
	}

	// Check Token EXPIRATION
	public boolean isTokenExpired( String token ) {
		return extractClaims( token ).getExpiration().before(new Date());
	}

	// Validate Token
	public boolean isTokenValid( String token, String email ) {
		final String extractedEmail = extractEmail( token );
		return extractedEmail.equals( email ) && !isTokenExpired( token ); 
	}

	public boolean isAccessToken(String token) {
	    return "access".equals(extractClaims(token).get("type"));
	}

	public String extractRole(String token) {
	    return extractClaims(token).get("role", String.class);
	}
}
