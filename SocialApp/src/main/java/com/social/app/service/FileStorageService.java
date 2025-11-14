package com.social.app.service;


import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.web.multipart.MultipartFile;

public class FileStorageService 
{
	private final Path root;
	
	public FileStorageService(@Value("${app.media.upload-dir}") String dir)
	{
		root = Paths.get(dir).toAbsolutePath().normalize();
		try
		{
			Files.createDirectories(root);
		}
		catch(IOException e)
		{
			throw new RuntimeException(e);
		}
	}
	
	public String store(MultipartFile file)
	{
		String ext = "";
		String original = file.getOriginalFilename();
		
		if(original != null && original.contains("."))
			ext = original.substring(original.lastIndexOf('.'));
		
		String name = UUID.randomUUID() + ext;
		
		try
		{
			Files.copy(file.getInputStream(), root.resolve(name), StandardCopyOption.REPLACE_EXISTING);
			return name;
		}
		catch (IOException e)
		{
			throw new RuntimeException(e);
		}
	}
	
	public Resource load(String filename)
	{
		try
		{
			Path file = root.resolve(filename);
			Resource res = new UrlResource(file.toUri());
			if(res.exists() && res.isReadable())
				return res;
			throw new RuntimeException("File not found.");
		}
		catch(MalformedURLException e)
		{
			throw new RuntimeException(e);
		}
	}
}
