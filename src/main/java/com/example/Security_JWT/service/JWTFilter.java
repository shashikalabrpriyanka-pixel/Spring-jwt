package com.example.Security_JWT.service;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Service
public class JWTFilter extends OncePerRequestFilter{
	
	@Autowired
	JwtService jwtService;
	
	@Autowired
	UserDetailsService detailsService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String authheader=request.getHeader("Authorization");
		System.out.println("Authorization ="+authheader);
		String username =null;
		String token=null;
		if(authheader !=null && authheader.startsWith("Bearer")) {
			token =authheader.substring(7);
			username=jwtService.extractUsername(token);
			System.out.println("username from token:"+username);
		
		}
		if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null) {
			
			UserDetails userByUsername=detailsService.loadUserByUsername(username);
			System.out.println("Username ="+username);
			System.out.println("Token valid ="+ jwtService.isVerifiedToken(token, userByUsername.getUsername()));
			if(jwtService.isVerifiedToken(token,userByUsername.getUsername())) {
				UsernamePasswordAuthenticationToken token2 =new UsernamePasswordAuthenticationToken
						(userByUsername,null,userByUsername.getAuthorities());
				
				SecurityContextHolder.getContext().setAuthentication(token2);
				System.out.println("Authentication set successfully");
			}
			
		}
		System.out.println("JWT filter executed");

		
		filterChain.doFilter(request, response);
	}
	
}
