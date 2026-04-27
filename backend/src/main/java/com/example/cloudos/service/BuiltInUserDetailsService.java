package com.example.cloudos.service;

import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.cloudos.model.User;
import com.example.cloudos.repository.UserRepository;

@Service
public class BuiltInUserDetailsService
	implements UserDetailsService
{
	private final UserRepository userRepository;

	public BuiltInUserDetailsService( UserRepository userRepository )
	{
		super();
		this.userRepository = userRepository;
	}

	@Transactional( readOnly = true )
	@Override
	public UserDetails loadUserByUsername( String username )
		throws UsernameNotFoundException
	{
		Optional<User> userResult = this.userRepository.findByEmail( username );
		if ( !userResult.isPresent() )
			throw new UsernameNotFoundException( "User not found: " + username );

		User user = userResult.get();

		return org.springframework.security.core.userdetails.User.builder()
			.username( user.getEmail() )
			.password( user.getPassword() )
			.roles( "USER" )
			.build();
	}

}
