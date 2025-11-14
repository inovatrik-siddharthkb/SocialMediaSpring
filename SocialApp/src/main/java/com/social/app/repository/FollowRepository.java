package com.social.app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.social.app.model.Follow;
import com.social.app.model.User;

public interface FollowRepository extends JpaRepository<Follow, Long> 
{
	boolean existsByFollowerAndFollowing(User f, User t);
	Optional<Follow> findByFollowerAndFollowing(User f, User t);
	List<Follow> findByFollower(User f);
	List<Follow> findByFollowing(User f);
}
