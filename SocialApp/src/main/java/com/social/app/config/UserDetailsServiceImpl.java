package com.social.app.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;

import org.springframework.stereotype.Service;

import java.util.Collections;

import com.social.app.model.User;
import com.social.app.repository.UserRepository;

@Service
public class UserDetailsServiceImpl implements UserDetailsService
{
	@Autowired
	private UserRepository userRepo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
	{
		User u = userRepo.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("Not found: " + username));
		
		return new org.springframework.security.core.userdetails.User(
				u.getUsername(), u.getPassword(), 
				Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + u.getRole().name())));
	}
}
