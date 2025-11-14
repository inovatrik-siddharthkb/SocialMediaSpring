package com.social.app.controller;

import com.social.app.model.*;
import com.social.app.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.*;

@RestController
@RequestMapping("/api/comments")
public class CommentController 
{
	@Autowired
	private PostRepository postRepo;
	@Autowired
	private CommentRepository commentRepo;
	@Autowired
	private UserRepository userRepo;
	
	@PostMapping("/{postId}")
	public ResponseEntity<?> addComment(@PathVariable Long postId, @RequestBody Map<String, String> body, Principal principal)
	{
		User me = userRepo.findByUsername(principal.getName()).orElseThrow();
		
		Post post = postRepo.findById(postId).orElseThrow();
		
		String text = body.get("text");
		
		Comment c = new Comment(post, me, text);
		commentRepo.save(c);
		return ResponseEntity.ok(c);
	}
	
	@GetMapping("/{postId}")
	public ResponseEntity<?> listComments(@PathVariable Long postId)
	{
		Post post = postRepo.findById(postId).orElseThrow();
		List<Comment> comments = commentRepo.findAll();
		List<Comment> result = new ArrayList<>();
		for(Comment c : comments)
			if(c.getPost().getId().equals(post.getId()))
				result.add(c);
		return ResponseEntity.ok(result);
	}
}
