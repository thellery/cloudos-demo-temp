package com.example.cloudos.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;

@Entity
@Table( name = "DESKTOP" )
public class Desktop
	extends UUIDPersistable
{
	public static final String DEFAULT_DESKTOP_NAME = "Default";

	@OneToOne( mappedBy = "desktop" )
	private User user;

	@Column( name = "NAME", nullable = false )
	private String name;

	@Column( name = "CREATION_TIME", nullable = false, unique = false )
	private LocalDateTime creationTime;

	@OneToMany( mappedBy = "desktop", cascade = CascadeType.ALL, orphanRemoval = true )
	@OrderColumn( name = "INDEX" )
	private List<ApplicationMenu> applicationMenus = new ArrayList<>();

	public User getUser()
	{
		return this.user;
	}

	public void setUser( User user )
	{
		this.user = user;
	}

	public String getName()
	{
		return this.name;
	}

	public void setName( String name )
	{
		this.name = name;
	}

	public LocalDateTime getCreationTime()
	{
		return this.creationTime;
	}

	public void setCreationTime( LocalDateTime creationTime )
	{
		this.creationTime = creationTime;
	}

	public List<ApplicationMenu> getApplicationMenus()
	{
		return this.applicationMenus;
	}

	@Override
	public String toString()
	{
		StringBuilder builder = new StringBuilder();
		builder.append( "Desktop [id=" );
		builder.append( getId() );
		builder.append( ", userId=" );
		builder.append( (this.user != null) ? this.user.getId() : "null" );
		builder.append( ", name=" );
		builder.append( this.name );
		builder.append( ", creationTime=" );
		builder.append( this.creationTime );
		builder.append( "]" );
		return builder.toString();
	}
}