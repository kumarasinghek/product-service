package com.ecommerce.productservice.service;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;

@Service
public class JwtService {

	private String SECRET = "mysecretkeymysecretkeymysecretkey";
	
	public String extractUsername(String token) {
			return Jwts.parserBuilder()
					.setSigningKey(SECRET.getBytes())
					.build()
					.parseClaimsJws(token)
					.getBody()
					.getSubject();
			
	}
	
}
