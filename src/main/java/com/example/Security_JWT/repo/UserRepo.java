package com.example.Security_JWT.repo;



import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Security_JWT.entity.User;

public interface UserRepo extends JpaRepository<User, Integer>{
	

	User findByusername(String username);
	
}
