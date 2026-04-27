package com.example.cloudos.web;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.cloudos.model.User;
import com.example.cloudos.service.JwtService;
import com.example.cloudos.service.UserService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthorizationFilter
	extends OncePerRequestFilter
{
	private final JwtService jwtService;

	private final UserService userService;

	private final UserDetailsService userDetailsService;

	public JwtAuthorizationFilter( JwtService jwtService, UserService userService, UserDetailsService userDetailsService )
	{
		super();
		this.jwtService = jwtService;
		this.userService = userService;
		this.userDetailsService = userDetailsService;
	}

	@Override
	protected void doFilterInternal( HttpServletRequest request,
		HttpServletResponse response,
		FilterChain filterChain )
		throws ServletException, IOException
	{
		String authHeader = request.getHeader( "Authorization" );

		if ( authHeader == null || !authHeader.startsWith( "Bearer " ) )
		{
			filterChain.doFilter( request, response );
			return;
		}

		// TODO: Fix on the ui side, this is a workaround for the fact that the ui is sending "undefined" as the token when the user is not logged in
		String token = authHeader.substring( 7 );
		if ( token.equals( "undefined" ) )
		{
			filterChain.doFilter( request, response );
			return;
		}

		String uuid = null;
		try
		{
			uuid = this.jwtService.extractUuid( token );
		}
		catch ( Exception e )
		{
			filterChain.doFilter( request, response );
			return;
		}

		if ( SecurityContextHolder.getContext().getAuthentication() == null )
		{
			User user = this.userService.getUser( uuid );
			if ( user != null )
			{
				if ( this.jwtService.isTokenValid( token, user ) )
				{
					UserDetails userDetails = this.userDetailsService.loadUserByUsername( user.getEmail() );
					UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken( userDetails, null, userDetails.getAuthorities() );

					SecurityContextHolder.getContext().setAuthentication( authentication );
				}
			}
		}

		filterChain.doFilter( request, response );
	}
}