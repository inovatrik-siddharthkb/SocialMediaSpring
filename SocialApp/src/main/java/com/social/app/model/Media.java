package com.social.app.model;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity
public class Media 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "post_id")
	private Post post;
	
	private String fileName;
	private String fileUrl;
	
	@Enumerated(EnumType.STRING)
	private MediaType type;
	
	public Media()
	{
		
	}

	public Media(Post post, String fileName, String fileUrl, MediaType type) 
	{
		this.post = post;
		this.fileName = fileName;
		this.fileUrl = fileUrl;
		this.type = type;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Post getPost() {
		return post;
	}

	public void setPost(Post post) {
		this.post = post;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFileUrl() {
		return fileUrl;
	}

	public void setFileUrl(String fileUrl) {
		this.fileUrl = fileUrl;
	}

	public MediaType getMediaType() {
		return type;
	}

	public void setMediaType(MediaType type) {
		this.type = type;
	}
	
}

