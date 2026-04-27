package com.example.cloudos.data.authentication;

public class AuthenticationResponse
{
	private String accessToken;
	private String refreshToken;

	public String getAccessToken()
	{
		return this.accessToken;
	}

	public void setAccessToken( String accessToken )
	{
		this.accessToken = accessToken;
	}

	public String getRefreshToken()
	{
		return this.refreshToken;
	}

	public void setRefreshToken( String refreshToken )
	{
		this.refreshToken = refreshToken;
	}
}
