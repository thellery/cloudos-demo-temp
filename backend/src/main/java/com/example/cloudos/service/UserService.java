package com.example.cloudos.service;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.Hibernate;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.cloudos.model.Desktop;
import com.example.cloudos.model.User;
import com.example.cloudos.repository.UserRepository;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Service
public class UserService
{
	private UserRepository userRepository;
	private PasswordEncoder passwordEncoder;
	private UserDetailsService userDetailsService;

	public UserService( UserRepository userRepository, PasswordEncoder passwordEncoder, UserDetailsService userDetailsService )
	{
		super();
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.userDetailsService = userDetailsService;
	}

	@Transactional
	public User createUser( String email, String password, String name, String inviterUserId )
	{
		User inviter = null;
		if ( inviterUserId != null )
		{
			inviter = getUser( inviterUserId );
			if ( inviter == null )
				throw new IllegalArgumentException( "Inviter user not found: " + inviterUserId );
		}
		LocalDateTime now = LocalDateTime.now();

		User user = new User();
		user.setEmail( email );
		user.setPassword( password );
		user.setName( name );
		user.setCreationTime( now );
		user.setInviterUser( inviter );

		Desktop desktop = new Desktop();
		desktop.setName( Desktop.DEFAULT_DESKTOP_NAME );
		desktop.setCreationTime( now );
		desktop.setUser( user );
		user.setDesktop( desktop );

		return this.userRepository.save( user );
	}

	@Transactional( readOnly = true )
	public User getUserByEmail( String email )
	{
		return this.userRepository.findByEmail( email ).orElse( null );
	}

	@Transactional( readOnly = true )
	public User getUser( String userId )
	{
		return this.userRepository.findById( userId ).orElse( null );
	}

	@Transactional
	public User modifyUser( String userId, @NotBlank String name, @NotBlank @Email String email )
	{
		User user = getUser( userId );
		if ( user == null )
			throw new IllegalArgumentException( "User not found: " + userId );

		boolean changed = false;
		boolean emailChanged = false;

		if ( !user.getName().equals( name ) )
		{
			user.setName( name );
			changed = true;
		}

		if ( !user.getEmail().equals( email ) )
		{
			if ( getUserByEmail( email ) != null )
				throw new IllegalArgumentException( "Email already in use: " + email );

			user.setEmail( email );
			changed = true;
			emailChanged = true;
		}

		if ( !changed )
			return user;

		user = this.userRepository.save( user );

		if ( emailChanged )
		{
			// Update the security context with the new email as the username
			UserDetails userDetails = this.userDetailsService.loadUserByUsername( user.getEmail() );

			UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken( userDetails, null, userDetails.getAuthorities() );

			SecurityContextHolder.getContext().setAuthentication( authentication );
		}

		return user;
	}

	@Transactional
	public User modifyUserPassword( @NotNull User user, @NotBlank String password )
	{
		User userToChange = getUser( user.getId() );
		if ( userToChange == null )
			throw new IllegalArgumentException( "User not found: " + user.getId() );

		boolean changed = false;

		String encodedPassword = this.passwordEncoder.encode( password );
		if ( !userToChange.getPassword().equals( encodedPassword ) )
		{
			userToChange.setPassword( encodedPassword );
			changed = true;
		}

		if ( !changed )
			return userToChange;

		return this.userRepository.save( user );
	}

	@Transactional
	public void deleteUser( String userId )
	{
		User user = getUser( userId );
		if ( user == null )
			throw new IllegalArgumentException( "User not found: " + userId );

		user.setInviterUser( null );
		for ( User otherUser : user.getInvitedUsers() )
		{
			otherUser.setInviterUser( null );
		}
		this.userRepository.saveAll( user.getInvitedUsers() );

		this.userRepository.deleteById( userId );
	}

	@Transactional( readOnly = true )
	public List<User> getAllInvitedUsers( String userId )
	{
		User user = getUser( userId );
		if ( user == null )
			throw new IllegalArgumentException( "User not found: " + userId );
		Hibernate.initialize( user.getInvitedUsers() );
		return user.getInvitedUsers();
	}
}
