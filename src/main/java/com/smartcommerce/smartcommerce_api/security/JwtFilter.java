package com.smartcommerce.smartcommerce_api.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class JwtFilter extends OncePerRequestFilter {

	private final JwtService jwtService;
	private final CustomUserDetailsService customUserDetailsService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

		final String authHeader = request.getHeader("Authorization");

		// Check Header
		if (authHeader == null || !authHeader.startsWith("Bearer ")) {
			log.debug("No JWT token found in request");
			filterChain.doFilter(request, response);
			return;
		}

		try {

			// Extract token
			final String jwt = authHeader.substring(7);
			final String email = jwtService.extractEmail(jwt);

			// Check if already authenticated
			if( email != null && SecurityContextHolder.getContext().getAuthentication() == null ) {
				
				// Load User
				UserDetails userDetails = customUserDetailsService.loadUserByUsername(email);
				
				// Validate Token
				if( jwtService.isTokenValid(jwt, userDetails.getUsername()) && jwtService.isAccessToken(jwt) ) {
					
					// Create authentication object
					UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
					authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
					
					// Set authentication
					SecurityContextHolder.getContext().setAuthentication(authToken);
					
					// log
					log.info("User authenticated succsessfully : {}", email);
				}
			}
		} catch (Exception e) {
			log.error("JWT authentiaction Failed : {}", e.getMessage());
		}
		
		filterChain.doFilter(request, response);
	}
}
