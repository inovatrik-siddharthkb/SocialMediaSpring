package com.social.app.controller;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.social.app.config.JwtUtils;
import com.social.app.model.Role;
import com.social.app.model.User;
import com.social.app.repository.UserRepository;

@RestController
@RequestMapping("/api/auth")
public class AuthController 
{
	@Autowired
	private AuthenticationManager authManager;
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private PasswordEncoder encoder;
	
	@Autowired
	private JwtUtils jwtUtils;
	
	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody RegisterRequest req)
	{
		if(userRepo.findByUsername(req.getUsername()).isPresent())
			return ResponseEntity.badRequest().body("Username exists.");
		
		User u = new User(req.getName(), req.getEmail(), req.getUsername(), 
				encoder.encode(req.getPassword()), req.getRole() == null ? Role.COMMON : req.getRole());
		userRepo.save(u);		
		return ResponseEntity.ok("Registered");
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequest req)
	{
		authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
		String token = jwtUtils.generateToken(req.getUsername());
		return ResponseEntity.ok(Collections.singletonMap("token", token));
	}
	
	public static class RegisterRequest
	{
		private String name, email, username, password;
		private Role role;
		
		public String getName()
		{
			return name;
		}
		
		public void setName(String n)
		{
			name = n;
		}
		
		public String getEmail()
		{
			return email;
		}
		
		public void setEmail(String e)
		{
			email = e;
		}
		
		public String getUsername()
		{
			return username;
		}
		
		public void setUsername(String u)
		{
			username = u;
		}
		
		public String getPassword()
		{
			return password;
		}
		
		public void setPassword(String p)
		{
			password = p;
		}
		
		public Role getRole()
		{
			return role;
		}
		
		public void setRole(Role r)
		{
			role = r;
		}
	}
	
	public static class LoginRequest
	{
		private String username, password;
		public String getUsername()
		{
			return username;
		}
		
		public void setUsername(String u)
		{
			username = u;
		}
		
		public String getPassword()
		{
			return password;
		}
		
		public void setPassword(String p)
		{
			password = p;
		}
	}
	
}
