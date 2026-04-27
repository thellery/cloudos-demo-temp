package com.example.cloudos.data.system;

public class ModifyAccountRequest
{
	private String email;

	private String fullName;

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

	public void setFullName( String name )
	{
		this.fullName = name;
	}
}
