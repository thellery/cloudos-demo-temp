package com.example.cloudos.data.system;

import java.time.LocalDateTime;

public class AccountData
{
	private String email;

	private String fullName;

	private LocalDateTime creationTime;

	private String inviterUser;

	public String getEmail()
	{
		return this.email;
	}

	public void setEmail( String email )
	{
		this.email = email;
	}

	public String getFullName()
	{
		return this.fullName;
	}

	public void setFullName( String fullName )
	{
		this.fullName = fullName;
	}

	public LocalDateTime getCreationTime()
	{
		return this.creationTime;
	}

	public void setCreationTime( LocalDateTime creationTime )
	{
		this.creationTime = creationTime;
	}

	public String getInviterUser()
	{
		return this.inviterUser;
	}

	public void setInviterUser( String inviterUser )
	{
		this.inviterUser = inviterUser;
	}
}
