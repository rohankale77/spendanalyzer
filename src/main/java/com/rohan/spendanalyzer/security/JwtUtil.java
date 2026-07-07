package com.rohan.spendanalyzer.security;

 // import files



import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;



@Component
public class JwtUtil {

	@Value("${app.jwt.secret}")
	private String secretKey;
	
	
	@Value("${app.jwt.expiration}")
	private long expiration;
	
	
	// take the raw strings and wraps them into hmacShaKey ---> object in Jwt Library
	
	private SecretKey getSigningKeys()
	{
		   return Keys.hmacShaKeyFor(secretKey.getBytes());
	}
	
	
	public String  generateToken(String email) {
		
		return Jwts.builder().subject(email).issuedAt(new Date()).expiration(new Date(System.currentTimeMillis()+expiration)).signWith(getSigningKeys()).compact();
	}
	
     // extractEmail() - read email from the token
	
	public String extractEmail(String token) {
		
		 return Jwts.parser().verifyWith(getSigningKeys()).build().parseSignedClaims(token).getPayload().getSubject();
	}
	
	
	public boolean validateToken(String token) {
		try {
			
			extractEmail(token); 
			return true;
		}
		catch(Exception e) {
			return false;
		}
	}
	
	
	
	 
	
	
}
