package com.social.app.controller;

import com.social.app.model.*;
import com.social.app.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.*;

@RestController
@RequestMapping
public class FollowController 
{
	@Autowired
	private UserRepository userRepo;
	@Autowired
	private FollowRepository followRepo;
	
	@PostMapping("/follow/{username}")
	public ResponseEntity<?> follow(@PathVariable String username, Principal principal)
	{
		User me = userRepo.findByUsername(principal.getName()).orElseThrow();
		User target = userRepo.findByUsername(username).orElseThrow();
		
		if(followRepo.existsByFollowerAndFollowing(me, target))
			return ResponseEntity.badRequest().body("Already Following");
		
		Follow f = new Follow(me, target);
		followRepo.save(f);
		return ResponseEntity.ok("Followed");
	}
	
	@PostMapping("/unfollow/{username}")
	public ResponseEntity<?> unfollow(@PathVariable String username, Principal principal)
	{
		User me = userRepo.findByUsername(principal.getName()).orElseThrow();
		User target = userRepo.findByUsername(username).orElseThrow();
		
		Optional<Follow> f = followRepo.findByFollowerAndFollowing(me, target);
		if(!f.isPresent())
			return ResponseEntity.badRequest().body("Not Following.");
		followRepo.delete(f.get());
		return ResponseEntity.ok("Unfollowed");
	}
	
	@GetMapping("/followers/{username}")
	public ResponseEntity<?> followers(@PathVariable String username)
	{
		User user = userRepo.findByUsername(username).orElseThrow();
		List<Follow> followers = followRepo.findByFollowing(user);
		List<User> result = new ArrayList<>();
		for (Follow f : followers)
			result.add(f.getFollower());
		return ResponseEntity.ok(result);
	}
	
	@GetMapping("/following/{username}")
	public ResponseEntity<?> following(@PathVariable String username)
	{
		User user = userRepo.findByUsername(username).orElseThrow();
		List<Follow> following = followRepo.findByFollower(user);
		List<User> result = new ArrayList<>();
		for(Follow f : following)
			result.add(f.getFollowing());
		return ResponseEntity.ok(result);
	}
}
