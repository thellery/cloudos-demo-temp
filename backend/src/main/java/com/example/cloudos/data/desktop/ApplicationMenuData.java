package com.example.cloudos.data.desktop;

import java.util.List;

public class ApplicationMenuData
{
	private String id;
	private String name;

	private List<ApplicationData> applications;

	public ApplicationMenuData()
	{
		super();
	}

	public ApplicationMenuData( String id, String name, List<ApplicationData> applications )
	{
		super();
		this.id = id;
		this.name = name;
		this.applications = applications;
	}

	public String getId()
	{
		return this.id;
	}

	public void setId( String id )
	{
		this.id = id;
	}

	public String getName()
	{
		return this.name;
	}

	public void setName( String name )
	{
		this.name = name;
	}

	public List<ApplicationData> getApplications()
	{
		return this.applications;
	}

	public void setApplications( List<ApplicationData> applications )
	{
		this.applications = applications;
	}
}
