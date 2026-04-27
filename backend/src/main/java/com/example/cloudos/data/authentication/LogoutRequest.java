package com.example.cloudos.data.authentication;

public class LogoutRequest
{
	private String refreshToken;

	public String getRefreshToken()
	{
		return this.refreshToken;
	}

	public void setRefreshToken( String refreshToken )
	{
		this.refreshToken = refreshToken;
	}
}
