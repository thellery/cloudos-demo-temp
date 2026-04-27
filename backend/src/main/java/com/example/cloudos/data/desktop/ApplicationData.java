package com.example.cloudos.data.desktop;

public class ApplicationData
{
	private String id;
	private String name;
	private String startColor;
	private String endColor;

	public ApplicationData()
	{
		super();
	}

	public ApplicationData( String id, String name, String startColor, String endColor )
	{
		super();
		this.id = id;
		this.name = name;
		this.startColor = startColor;
		this.endColor = endColor;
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

	public String getStartColor()
	{
		return this.startColor;
	}

	public void setStartColor( String startColor )
	{
		this.startColor = startColor;
	}

	public String getEndColor()
	{
		return this.endColor;
	}

	public void setEndColor( String endColor )
	{
		this.endColor = endColor;
	}
}
