package com.example.cloudos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table( name = "APPLICATION" )
public class Application
	extends UUIDPersistable
{
	@Column( name = "NAME", nullable = false )
	private String name;

	private String startColor;

	private String endColor;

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

	@Override
	public String toString()
	{
		StringBuilder builder = new StringBuilder();
		builder.append( "Application [id=" );
		builder.append( getId() );
		builder.append( ", name=" );
		builder.append( this.name );
		builder.append( ", startColor=" );
		builder.append( this.startColor );
		builder.append( ", endColor=" );
		builder.append( this.endColor );
		builder.append( "]" );
		return builder.toString();
	}

}
