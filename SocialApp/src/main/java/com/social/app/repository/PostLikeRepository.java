package com.social.app.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.social.app.model.Post;
import com.social.app.model.PostLike;
import com.social.app.model.User;

public interface PostLikeRepository extends JpaRepository<PostLike, Long> 
{
	boolean existsByPostAndUser(Post p, User u);
	Optional<PostLike> findByPostAndUser(Post p, User u);
}
