package com.example.Security_JWT.service;
import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    public String generateToken(String username) {

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(getKey())
                .compact();
    }

    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    
//    extracting username form jwt token
	public   String extractUsername(String token) {
		return Jwts.parser()
		.verifyWith((SecretKey)getKey())
		.build()
		.parseSignedClaims(token)
		.getPayload()
		.getSubject();
		
		
	}
	
//	extarcting expiry date of jwt token
	public Date extractExpiration(String token) {
	    return Jwts.parser()
	        .verifyWith((SecretKey)getKey())          // SecretKey returned by getKey()
	        .build()
	        .parseSignedClaims(token)      // new API method
	        .getPayload()
	        .getExpiration();
	}
	
//	to check is token is valid or expired
	public boolean isExpired(String token) {
		return extractExpiration(token).before(new Date());
	}
	
	
//	verifying token
	public boolean isVerifiedToken(String token,String username) {
		String uname=extractUsername(token);
		return uname.equals(username) && !isExpired(token);
	}
			

}