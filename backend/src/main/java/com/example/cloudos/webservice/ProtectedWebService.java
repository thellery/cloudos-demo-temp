package com.example.cloudos.webservice;

import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.cloudos.model.User;
import com.example.cloudos.service.UserService;

public abstract class ProtectedWebService
{
	private final UserService userService;

	public ProtectedWebService( UserService userService )
	{
		super();
		this.userService = userService;
	}

	protected UserService getUserService()
	{
		return this.userService;
	}

	protected User getCurrentUser()
	{
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if ( authentication == null || !authentication.isAuthenticated() )
			throw new InsufficientAuthenticationException( "User is not authenticated" );

		UserDetails userDetails = (UserDetails) authentication.getPrincipal();
		String username = userDetails.getUsername();
		User user = this.userService.getUserByEmail( username );
		if ( user == null )
			throw new InsufficientAuthenticationException( "Authenticated user not found: " + username );
		return user;
	}
}
