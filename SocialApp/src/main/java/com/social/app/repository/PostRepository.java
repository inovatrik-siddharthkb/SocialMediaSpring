package com.social.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.social.app.model.Post;

public interface PostRepository extends JpaRepository<Post, Long> 
{
	
}
