package com.example.cloudos.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table( name = "USERS" )
public class User
	extends UUIDPersistable
{
	@Column( name = "EMAIL", nullable = false )
	private String email;

	@Column( name = "NAME", nullable = false )
	private String name;

	@Column( name = "PASSWORD", nullable = false )
	private String password;

	@Column( name = "CREATION_TIME", nullable = false )
	private LocalDateTime creationTime;

	@OneToOne( cascade = CascadeType.ALL )
	@JoinColumn( name = "DESKTOP_ID", nullable = false )
	private Desktop desktop;

	@OneToMany( mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true )
	private List<UserInvitation> invitations;

	@ManyToOne
	@JoinColumn( name = "INVITER_USER_ID", nullable = true )
	private User inviterUser;

	@OneToMany( mappedBy = "inviterUser" )
	private List<User> invitedUsers = new ArrayList<>();

	public String getEmail()
	{
		return this.email;
	}

	public void setEmail( String email )
	{
		this.email = email;
	}

	public String getName()
	{
		return this.name;
	}

	public void setName( String name )
	{
		this.name = name;
	}

	public String getPassword()
	{
		return this.password;
	}

	public void setPassword( String password )
	{
		this.password = password;
	}

	public LocalDateTime getCreationTime()
	{
		return this.creationTime;
	}

	public void setCreationTime( LocalDateTime creationTime )
	{
		this.creationTime = creationTime;
	}

	public Desktop getDesktop()
	{
		return this.desktop;
	}

	public void setDesktop( Desktop desktop )
	{
		this.desktop = desktop;
	}

	public List<UserInvitation> getInvitations()
	{
		return this.invitations;
	}

	public User getInviterUser()
	{
		return this.inviterUser;
	}

	public void setInviterUser( User inviterUser )
	{
		this.inviterUser = inviterUser;
	}

	public List<User> getInvitedUsers()
	{
		return this.invitedUsers;
	}

	@Override
	public String toString()
	{
		StringBuilder builder = new StringBuilder();
		builder.append( "User [id=" );
		builder.append( getId() );
		builder.append( ", email=" );
		builder.append( this.email );
		builder.append( ", name=" );
		builder.append( this.name );
		builder.append( ", password=" );
		builder.append( "********" );
		builder.append( ", creationTime=" );
		builder.append( this.creationTime );
		builder.append( "]" );
		return builder.toString();
	}
}
