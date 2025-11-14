package com.social.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.social.app.model.Media;

public interface MediaRepository extends JpaRepository<Media, Long>
{

}
