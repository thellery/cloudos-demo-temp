package com.example.cloudos.webservice;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.cloudos.data.system.AccountData;
import com.example.cloudos.data.system.UserData;
import com.example.cloudos.data.system.UserInvitationData;
import com.example.cloudos.model.User;
import com.example.cloudos.model.UserInvitation;
import com.example.cloudos.service.UserInvitationService;
import com.example.cloudos.service.UserService;

@Service
public class AccountWebService
	extends ProtectedWebService
{
	private final UserInvitationService userInvitationService;

	public AccountWebService( UserService userService, UserInvitationService userInvitationService )
	{
		super( userService );
		this.userInvitationService = userInvitationService;
	}

	public AccountData getAccount()
	{
		User user = getCurrentUser();

		AccountData data = new AccountData();
		data.setEmail( user.getEmail() );
		data.setFullName( user.getName() );
		data.setCreationTime( user.getCreationTime() );

		User inviterUser = user.getInviterUser();
		if ( inviterUser != null )
		{
			data.setInviterUser( inviterUser.getName() + " [" + inviterUser.getEmail() + "]" );
		}
		return data;
	}

	public void deleteAccount()
	{
		User user = getCurrentUser();

		getUserService().deleteUser( user.getId() );
	}

	public void modifyAccount( String name, String email )
	{
		User user = getCurrentUser();

		getUserService().modifyUser( user.getId(), name, email );
	}

	protected UserInvitationData createInvitationData( UserInvitation invitation )
	{
		UserInvitationData data = new UserInvitationData();
		data.setId( invitation.getId() );
		data.setEmail( invitation.getEmail() );
		data.setCreationTime( invitation.getCreationTime() );
		data.setStatus( invitation.getStatus().name() );
		return data;
	}

	public List<UserInvitationData> getInvitations()
	{
		User user = getCurrentUser();
		List<UserInvitation> invitations = this.userInvitationService.getInvitationsByUser( user.getId() );

		List<UserInvitationData> result = new ArrayList<>();
		for ( UserInvitation invitation : invitations )
		{
			result.add( createInvitationData( invitation ) );
		}
		return result;
	}

	public UserInvitationData createInvitation( String email )
	{
		User user = getCurrentUser();
		UserInvitation invitation = this.userInvitationService.createInvitation( user.getId(), email );
		return createInvitationData( invitation );
	}

	public List<UserData> getInvitedUsers()
	{
		User user = getCurrentUser();
		List<User> invitedUsers = getUserService().getAllInvitedUsers( user.getId() );

		List<UserData> result = new ArrayList<>();
		for ( User invitedUser : invitedUsers )
		{
			UserData data = new UserData();
			data.setEmail( invitedUser.getEmail() );
			data.setId( invitedUser.getId() );
			data.setName( invitedUser.getName() );
			result.add( data );
		}
		return result;
	}
}
