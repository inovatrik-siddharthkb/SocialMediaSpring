package com.social.app.controller;

import java.security.Principal;
import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.social.app.model.*;
import com.social.app.repository.*;
import com.social.app.service.FileStorageService;

@RestController
@RequestMapping("api/posts")
public class PostController 
{
	@Autowired
	private PostRepository postRepo;
	@Autowired
	private UserRepository userRepo;
	@Autowired
	private MediaRepository mediaRepo;
	@Autowired
	private FileStorageService fileService;
	
	@PostMapping(consumes = { "multipart/form-data"})
	public ResponseEntity<?> createPost(@RequestPart(value = "text", required = false) String text,
			@RequestPart(value = "files", required = false) List<MultipartFile> files, Principal principal)
	{
		User author = userRepo.findByUsername(principal.getName()).orElseThrow();
		Post post = new Post(author, text);
		postRepo.save(post);
		
		if(files != null)
		{
			for (MultipartFile file : files)
			{
				String stored = fileService.store(file);
				String contentType = file.getContentType() != null ? file.getContentType() : "";
				MediaType mediaType;
				if(contentType.startsWith("video"))
					mediaType = MediaType.VIDEO;
				else if(contentType.startsWith("audio"))
					mediaType = MediaType.AUDIO;
				else 
					mediaType = MediaType.IMAGE;
				Media m = new Media(post, stored, "/media/files/" + stored, mediaType);
				mediaRepo.save(m);
			}
		}
		return ResponseEntity.ok(post);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getPost(@PathVariable Long id)
	{
		Optional<Post> p = postRepo.findById(id);
		if(!p.isPresent())
			return ResponseEntity.notFound().build();
		return ResponseEntity.ok(p.get());
	}
	
	@GetMapping
	public ResponseEntity<?> allPosts()
	{
		return ResponseEntity.ok(postRepo.findAll());
	}
	
}
