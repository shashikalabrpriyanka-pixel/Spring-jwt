package com.example.Security_JWT.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication; // ✅ correct import

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.Security_JWT.entity.User;
import com.example.Security_JWT.repo.UserRepo;	


@Service
public class Userservice {

	@Autowired
	PasswordEncoder encoder;
	@Autowired
	UserRepo repo;
	
	@Autowired
	AuthenticationManager manager;
	
	@Autowired
	JwtService jwtservice;
	
	public User saveUser(User u) {
		u.setPassword(encoder.encode(u.getPassword()));
		return repo.save(u);
	}

	public String verifyUser(User u) {
		Authentication authenticate=
				manager.authenticate(new UsernamePasswordAuthenticationToken(u.getUsername(),u.getPassword() ));
		if(authenticate.isAuthenticated()) {
			return jwtservice.generateToken(u.getUsername());
		}
		return "no valid user";
	}
	
}