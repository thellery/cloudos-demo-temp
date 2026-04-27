package com.example.cloudos.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.cloudos.data.authentication.AuthenticationResponse;
import com.example.cloudos.data.authentication.LoginRequest;
import com.example.cloudos.data.authentication.LogoutRequest;
import com.example.cloudos.data.authentication.RefreshTokenRequest;
import com.example.cloudos.webservice.AuthenticationWebService;

@RestController
@RequestMapping( "/api/auth" )
public class AuthenticationController
{
	private final AuthenticationWebService authService;

	public AuthenticationController( AuthenticationWebService authService )
	{
		super();
		this.authService = authService;
	}

	@PostMapping( "/login" )
	public AuthenticationResponse login( @RequestBody LoginRequest request )
	{
		return this.authService.login( request.getEmail(), request.getPassword() );
	}

	@PostMapping( "/refresh" )
	public AuthenticationResponse refresh( @RequestBody RefreshTokenRequest request )
	{
		return this.authService.refresh( request.getRefreshToken() );
	}

	@PostMapping( "/logout" )
	public void logout( @RequestBody LogoutRequest request )
	{
		this.authService.logout( request.getRefreshToken() );
	}
}
