package com.example.cloudos.service;

import java.util.Base64;
import java.util.Date;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Service;

import com.example.cloudos.configuration.JwtConfigurationProperties;
import com.example.cloudos.model.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;

@Service
public class JwtService
{
	private static final Log log = LogFactory.getLog( JwtService.class );

	private final JwtConfigurationProperties jwtConfiguration;
	private SecretKey secretKey;

	public JwtService( JwtConfigurationProperties jwtConfiguration )
	{
		super();
		this.jwtConfiguration = jwtConfiguration;
	}

	@PostConstruct
	public void initialize()
	{
		String secretKey = this.jwtConfiguration.getSecretKey();
		if ( StringUtils.isBlank( secretKey ) )
		{
			throw new IllegalStateException( "JWT secret key must be configured" );
		}
		byte[] keyBytes = Base64.getDecoder().decode( secretKey );
		this.secretKey = Keys.hmacShaKeyFor( keyBytes );
	}

	protected String buildToken( String uuid, int expirationMins, Map<String, Object> extraClaims )
	{
		Date now = new Date();
		Date expiry = new Date( now.getTime() + expirationMins * 60 * 1000 );
		extraClaims = extraClaims != null ? extraClaims : Map.of();

		return Jwts.builder()
			.setClaims( extraClaims )
			.setSubject( uuid )
			.setIssuedAt( now )
			.setExpiration( expiry )
			.signWith( this.secretKey, SignatureAlgorithm.HS256 )
			.compact();
	}

	public String extractUuid( String token )
	{
		return extractClaim( token, Claims::getSubject );
	}

	public String extractEmail( String token )
	{
		return extractClaim( token, ( c ) -> c.get( "email", String.class ) );
	}

	public <T> T extractClaim( String token, Function<Claims, T> resolver )
	{
		Claims claims = Jwts.parserBuilder()
			.setSigningKey( this.secretKey )
			.build()
			.parseClaimsJws( token )
			.getBody();
		return resolver.apply( claims );
	}

	public boolean isTokenValid( String token, User user )
	{
		String userId = extractUuid( token );
		return userId.equals( user.getId() ) && !isTokenExpired( token );
	}

	private boolean isTokenExpired( String token )
	{
		Date exp = extractClaim( token, Claims::getExpiration );
		if ( exp.before( new Date() ) )
		{
			if ( log.isInfoEnabled() )
				log.info( "Token expired: " + token );
			return true;
		}
		return false;
	}

	public String generateAccessToken( User user )
	{
		String userId = user.getId();
		Map<String, Object> extraClaims = Map.of(
			"fullName", user.getName(),
			"email", user.getEmail() //
		);
		String token = buildToken( userId, this.jwtConfiguration.getAccessTokenExpiration(), extraClaims );

		if ( log.isInfoEnabled() )
			log.info( "Generated access token for user: " + userId + " (email: " + user.getEmail() + ")" );

		return token;
	}

	public String generateRefreshToken( User user )
	{
		String userId = user.getId();
		String token = buildToken( userId, this.jwtConfiguration.getRefreshTokenExpiration(), null );

		if ( log.isInfoEnabled() )
			log.info( "Generated refresh token for user: " + userId + " (email: " + user.getEmail() + ")" );

		return token;
	}

	public boolean invalidateRefreshToken( String refreshToken )
	{
		if ( isTokenExpired( refreshToken ) )
		{
			if ( log.isInfoEnabled() )
				log.info( "Refresh token already expired: " + refreshToken );
			return false;
		}

		String userId = extractUuid( refreshToken );

		if ( log.isInfoEnabled() )
			log.info( "Invalidating refresh token for user: " + userId );

		return true;
	}
}
