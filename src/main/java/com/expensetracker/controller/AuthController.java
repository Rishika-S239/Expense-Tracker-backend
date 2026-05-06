package com.expensetracker.controller;


import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.expensetracker.dto.AuthRequest;
import com.expensetracker.entity.User;
import com.expensetracker.repository.UserRepository;
import com.expensetracker.security.JwtUtil;

@CrossOrigin(origins = "https://jovial-gaufre-e47fae.netlify.app")
@RestController
@RequestMapping("/auth")
public class AuthController {
	
	private UserRepository userRepository;
	private BCryptPasswordEncoder passwordEncoder;
	public AuthController(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
		super();
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}
	
	@PostMapping("/register")
	public String register(@RequestBody AuthRequest request) {
		
		if(userRepository.findByUsername(request.getUsername()).isPresent()) {
			return "Username already exists";
		}
		
		User user = new User();
		user.setUsername(request.getUsername());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		
		userRepository.save(user);
		
		return "User Registered Successfully";
	}
	
	@PostMapping("/login")
	public String login(@RequestBody AuthRequest request) {
		User user= userRepository.findByUsername(request.getUsername()).orElse(null);
		
		if(user == null) {
			return "Invalid Username";
		}
		
		if(!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
			return "Invalid Password";
		}
		
		String token = JwtUtil.generateToken(user.getUsername());
		return token;
	}

}
