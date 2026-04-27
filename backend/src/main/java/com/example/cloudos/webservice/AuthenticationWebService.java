package com.example.cloudos.webservice;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.example.cloudos.data.authentication.AuthenticationResponse;
import com.example.cloudos.model.User;
import com.example.cloudos.service.JwtService;
import com.example.cloudos.service.UserService;

@Service
public class AuthenticationWebService
{
	private static final Log log = LogFactory.getLog( AuthenticationWebService.class );

	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;
	private final UserService userService;

	public AuthenticationWebService( AuthenticationManager authenticationManager, JwtService jwtService, UserService userService )
	{
		this.authenticationManager = authenticationManager;
		this.jwtService = jwtService;
		this.userService = userService;
	}

	public AuthenticationResponse login( String email, String password )
	{
		try
		{
			@SuppressWarnings( "unused" )
			Authentication authentication = this.authenticationManager.authenticate( new UsernamePasswordAuthenticationToken( email, password ) );

			User user = this.userService.getUserByEmail( email );

			AuthenticationResponse result = buildAuthResponse( user );

			if ( log.isInfoEnabled() )
				log.info( "User logged in: " + email );

			return result;
		}
		catch ( Exception e )
		{
			if ( log.isErrorEnabled() )
				log.error( "Login failed for user: " + email, e );
			throw e;
		}
	}

	public AuthenticationResponse refresh( String refreshToken )
	{
		String uuid = this.jwtService.extractUuid( refreshToken );
		User user = this.userService.getUser( uuid );
		if ( user == null )
		{
			if ( log.isErrorEnabled() )
				log.error( "User not found for refresh token uuid: " + uuid );
			return null;
		}
		if ( !this.jwtService.isTokenValid( refreshToken, user ) )
		{
			if ( log.isErrorEnabled() )
				log.error( "Refresh Token is invalid for uuid: " + uuid );
		}

		return buildAuthResponse( user );
	}

	public void logout( String refreshToken )
	{
		String uuid = this.jwtService.extractUuid( refreshToken );
		User user = this.userService.getUser( uuid );

		if ( user == null || !this.jwtService.isTokenValid( refreshToken, user ) )
		{
			if ( log.isWarnEnabled() )
				log.warn( "Invalid refresh token for logout: " + uuid );
			return;
		}

		if ( this.jwtService.invalidateRefreshToken( refreshToken ) )
		{
			if ( log.isInfoEnabled() )
				log.info( "User logged out: " + user.getEmail() );
		}
		else
		{
			if ( log.isWarnEnabled() )
				log.warn( "Failed to invalidate refresh token for user: " + user.getEmail() );
		}
	}

	protected AuthenticationResponse buildAuthResponse( User user )
	{
		String accessToken = this.jwtService.generateAccessToken( user );
		String refreshToken = this.jwtService.generateRefreshToken( user );

		AuthenticationResponse authentication = new AuthenticationResponse();
		authentication.setAccessToken( accessToken );
		authentication.setRefreshToken( refreshToken );
		return authentication;
	}
}
