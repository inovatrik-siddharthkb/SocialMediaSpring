package com.social.app.controller;

import com.social.app.model.*;
import com.social.app.repository.*;

import java.security.Principal;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/likes")
public class LikeController 
{
	@Autowired
	private PostRepository postRepo;
	@Autowired
	private UserRepository userRepo;
	@Autowired
	private PostLikeRepository likeRepo;
	
	@PostMapping("/{postId}")
	public ResponseEntity<?> like(@PathVariable Long postId, Principal principal)
	{
		User me = userRepo.findByUsername(principal.getName()).orElseThrow();
		
		Post post = postRepo.findById(postId).orElseThrow();
		if(likeRepo.existsByPostAndUser(post, me))
			return ResponseEntity.badRequest().body("Already liked.");
		
		PostLike like = new PostLike(post, me);
		likeRepo.save(like);
		return ResponseEntity.ok("Liked");
	}
	
	@DeleteMapping("/{postId}")
	public ResponseEntity<?> unlike(@PathVariable Long postId, Principal principal)
	{
		User me = userRepo.findByUsername(principal.getName()).orElseThrow();
		
		Post post = postRepo.findById(postId).orElseThrow();
		
		Optional<PostLike> like = likeRepo.findByPostAndUser(post, me);
		
		if(!like.isPresent())
			return ResponseEntity.badRequest().body("Not liked");
		likeRepo.delete(like.get());
		return ResponseEntity.ok("Unliked");
	}
		
}
