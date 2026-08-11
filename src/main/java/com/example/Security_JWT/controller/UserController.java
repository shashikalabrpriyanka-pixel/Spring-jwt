package com.example.Security_JWT.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Security_JWT.entity.User;
import com.example.Security_JWT.service.Userservice;

@RestController
public class UserController {

	@Autowired
	Userservice service;
	
	@PostMapping("/save")
	public User saveUser(@RequestBody User u) {
		return service.saveUser(u);
	}
	
	@PostMapping("/verify")
	public String verifyUser(@RequestBody User u) {
		return service.verifyUser(u);
	}
	
	@GetMapping("/admin")
	public String adminVerification() {
		return "only admin can access";
	}
}
