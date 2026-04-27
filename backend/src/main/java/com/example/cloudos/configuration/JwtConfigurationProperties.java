package com.example.cloudos.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties( prefix = "jwt" )
public class JwtConfigurationProperties
{
	private String secretKey;

	private int accessTokenExpiration;

	private int refreshTokenExpiration;

	public String getSecretKey()
	{
		return this.secretKey;
	}

	public void setSecretKey( String secretKey )
	{
		this.secretKey = secretKey;
	}

	public int getAccessTokenExpiration()
	{
		return this.accessTokenExpiration;
	}

	public void setAccessTokenExpiration( int accessTokenExpiration )
	{
		this.accessTokenExpiration = accessTokenExpiration;
	}

	public int getRefreshTokenExpiration()
	{
		return this.refreshTokenExpiration;
	}

	public void setRefreshTokenExpiration( int refreshTokenExpiration )
	{
		this.refreshTokenExpiration = refreshTokenExpiration;
	}

}
