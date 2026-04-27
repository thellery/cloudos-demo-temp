package com.example.cloudos.data.system;

import java.time.LocalDateTime;

public class UserInvitationData
{
	private String id;
	private String email;
	private String status;
	private LocalDateTime creationTime;

	public String getId()
	{
		return this.id;
	}

	public void setId( String id )
	{
		this.id = id;
	}

	public String getEmail()
	{
		return this.email;
	}

	public void setEmail( String email )
	{
		this.email = email;
	}

	public String getStatus()
	{
		return this.status;
	}

	public void setStatus( String status )
	{
		this.status = status;
	}

	public LocalDateTime getCreationTime()
	{
		return this.creationTime;
	}

	public void setCreationTime( LocalDateTime creationTime )
	{
		this.creationTime = creationTime;
	}
}
