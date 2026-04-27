package com.example.cloudos.configuration;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.cloudos.web.JwtAuthorizationFilter;

@Configuration
@EnableWebSecurity
@EnableConfigurationProperties( JwtConfigurationProperties.class )
public class SecurityConfiguration
{
	private final JwtAuthorizationFilter jwtAuthFilter;
	private final UserDetailsService userDetailsService;

	public SecurityConfiguration( JwtAuthorizationFilter jwtAuthFilter,
		UserDetailsService userDetailsService )
	{
		this.jwtAuthFilter = jwtAuthFilter;
		this.userDetailsService = userDetailsService;
	}

	@Bean
	public SecurityFilterChain securityFilterChain( HttpSecurity http ) throws Exception
	{

		http
			.csrf( csrf -> csrf.disable() )

			.headers( headers -> headers.frameOptions( frame -> frame.disable() ) ) // For H2 console (it is demo)

			.sessionManagement( session -> session.sessionCreationPolicy( SessionCreationPolicy.STATELESS ) )

			.authorizeHttpRequests( auth -> auth
				.requestMatchers(
					// React routes (permit all, React will handle authentication on client side)
					"/login",
					"/dashboard",
					// API endpoints for authentication
					"/api/auth/login",
					"/api/auth/refresh",
					"/api/auth/logout",
					// Static content
					"/",
					"/index.html",
					"/static/**",
					"/assets/**",
					// Permit H2 console for testing (it is demo)
					"/h2-console/**",
					// Permit Swagger UI for testing (it is demo)
					"/swagger-ui.html",
					"/swagger-ui/**",
					"/v3/api-docs/**" )
				.permitAll()
				.anyRequest().authenticated() )

			.userDetailsService( this.userDetailsService )

			.addFilterBefore( this.jwtAuthFilter, UsernamePasswordAuthenticationFilter.class );

		return http.build();
	}

	@Bean
	public AuthenticationManager authenticationManager( AuthenticationConfiguration config )
		throws Exception
	{
		return config.getAuthenticationManager();
	}
}
