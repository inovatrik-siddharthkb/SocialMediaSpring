package com.social.app.config;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtUtils 
{
	@Value("${app.jwt.secret}")
	private String jwtSecret;
	
	@Value("${app.jwt.expirationMs}")
	private int jwtExpirationMs;
	
	@Autowired
	private JwtProperties jwtProps;
	
	public String generateToken(String username)
	{
		return Jwts.builder()
				.setSubject(username)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
				.signWith(SignatureAlgorithm.HS512, jwtSecret)
				.compact();
	}
	
	public String getUsernameFromToken(String token)
	{
		return Jwts.parser().setSigningKey(jwtSecret)
				.parseClaimsJws(token).getBody().getSubject();
	}
	
	public boolean validateToken(String token)
	{
		try
		{
			Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token);
			return true;
		}
		catch(JwtException | IllegalArgumentException e)
		{
			return false;
		}
	}
}
