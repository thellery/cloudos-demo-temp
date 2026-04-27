package com.example.cloudos.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table( name = "USER_INVITATION", uniqueConstraints =
{
	@UniqueConstraint( name = "USER_INVITATION_EMAIL", columnNames =
	{
		"USER_ID",
		"EMAIL"
	} )
} )
public class UserInvitation
	extends UUIDPersistable
{
	public static enum Status
	{
		PENDING,
		ACCEPTED,
		EXPIRED
	}

	@ManyToOne
	@JoinColumn( name = "USER_ID", nullable = false )
	private User user;

	@Column( name = "EMAIL", nullable = false )
	private String email;

	@Column( name = "CREATION_TIME", nullable = false )
	private LocalDateTime creationTime;

	@Enumerated( EnumType.STRING )
	@Column( name = "STATUS", nullable = false )
	private Status status;

	@ManyToOne
	@JoinColumn( name = "INVITED_USER_ID" )
	private User invitedUser;

	public User getUser()
	{
		return this.user;
	}

	public void setUser( User user )
	{
		this.user = user;
	}

	public String getEmail()
	{
		return this.email;
	}

	public void setEmail( String email )
	{
		this.email = email;
	}

	public LocalDateTime getCreationTime()
	{
		return this.creationTime;
	}

	public void setCreationTime( LocalDateTime creationTime )
	{
		this.creationTime = creationTime;
	}

	public Status getStatus()
	{
		return this.status;
	}

	public void setStatus( Status status )
	{
		this.status = status;
	}

	public User getInvitedUser()
	{
		return this.invitedUser;
	}

	public void setInvitedUser( User invitedUser )
	{
		this.invitedUser = invitedUser;
	}

	@Override
	public String toString()
	{
		StringBuilder builder = new StringBuilder();
		builder.append( "UserInvitation [id=" );
		builder.append( getId() );
		builder.append( ", user=" );
		builder.append( this.user != null ? this.user.getId() : "null" );
		builder.append( ", email=" );
		builder.append( this.email );
		builder.append( ", creationTime=" );
		builder.append( this.creationTime );
		builder.append( ", status=" );
		builder.append( this.status );
		builder.append( "]" );
		return builder.toString();
	}
}