package com.social.app.controller;

import com.social.app.service.FileStorageService;

import java.net.URLConnection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/media")
public class MediaController 
{
	@Autowired
	private FileStorageService storage;
	
	@GetMapping("/files/{filename:.+}")
	public ResponseEntity<Resource>serve(@PathVariable String filename)
	{
		Resource r = storage.load(filename);
		String ct = URLConnection.guessContentTypeFromName(filename);
		return ResponseEntity.ok()
		 .contentType(ct != null ? MediaType.parseMediaType(ct) : MediaType.APPLICATION_OCTET_STREAM).body(r);
	}
}
