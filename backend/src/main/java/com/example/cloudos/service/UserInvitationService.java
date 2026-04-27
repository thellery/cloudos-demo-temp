package com.example.cloudos.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.cloudos.model.User;
import com.example.cloudos.model.UserInvitation;
import com.example.cloudos.repository.UserInvitationRepository;
import com.example.cloudos.repository.UserRepository;

@Service
public class UserInvitationService
{
	private final UserInvitationRepository userInvitationRepository;
	private final UserRepository userRepository;

	public UserInvitationService( UserInvitationRepository userInvitationRepository, UserRepository userRepository )
	{
		this.userInvitationRepository = userInvitationRepository;
		this.userRepository = userRepository;
	}

	@Transactional( readOnly = true )
	public UserInvitation getUserInvitation( String userId, String email )
	{
		return this.userInvitationRepository.findByUserIdAndEmail( userId, email ).orElse( null );
	}

	@Transactional
	public UserInvitation createInvitation( String userId, String email )
	{
		User user = this.userRepository.findById( userId ).orElse( null );
		if ( user == null )
			throw new IllegalArgumentException( "Inviter user not found" );

		this.userInvitationRepository.findByUserIdAndEmail( userId, email ).ifPresent( ( i ) ->
		{
			throw new IllegalArgumentException( "Invitation already exists by this user and for this email" );
		} );

		UserInvitation invitation = new UserInvitation();
		invitation.setUser( user );
		invitation.setEmail( email );
		invitation.setCreationTime( LocalDateTime.now() );
		invitation.setStatus( UserInvitation.Status.PENDING );

		user.getInvitations().add( invitation );
		this.userRepository.save( user );

		return this.userInvitationRepository.findByUserIdAndEmail( userId, email ).get();

	}

	@Transactional
	public void acceptInvitation( String invitationId, String invitedUserId )
	{
		UserInvitation invitation = this.userInvitationRepository.findById( invitationId )
			.orElseThrow( () -> new IllegalArgumentException( "Invitation not found" ) );

		if ( invitation.getStatus() != UserInvitation.Status.PENDING )
			throw new IllegalStateException( "Invitation is not in PENDING state" );

		User invitedUser = this.userRepository.findById( invitedUserId ).orElseThrow( () -> new IllegalArgumentException( "Invited user not found" ) );

		invitation.setStatus( UserInvitation.Status.ACCEPTED );
		invitation.setInvitedUser( invitedUser );
		this.userInvitationRepository.save( invitation );
	}

	@Transactional
	public boolean expireInvitation( String invitationId )
	{
		UserInvitation invitation = this.userInvitationRepository.findById( invitationId )
			.orElseThrow( () -> new IllegalArgumentException( "Invitation not found" ) );

		if ( invitation.getStatus() != UserInvitation.Status.PENDING )
			return false;

		invitation.setStatus( UserInvitation.Status.EXPIRED );
		this.userInvitationRepository.save( invitation );
		return true;
	}

	@Transactional
	public void deleteInvitation( String invitationId )
	{
		UserInvitation invitation = this.userInvitationRepository.findById( invitationId )
			.orElseThrow( () -> new IllegalArgumentException( "Invitation not found" ) );

		User user = invitation.getUser();
		user.getInvitations().remove( invitation );
		this.userRepository.save( user );
	}

	@Transactional( readOnly = true )
	public List<UserInvitation> getInvitationsByUser( String userId )
	{
		return this.userInvitationRepository.findByUserIdOrderByCreationTimeDesc( userId );
	}
}
