package com.example.cloudos.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;

@Entity
@Table( name = "APPLICATION_MENU" )
public class ApplicationMenu
	extends UUIDPersistable
{
	@ManyToOne
	@JoinColumn( name = "DESKTOP_ID", nullable = false )
	private Desktop desktop;

// @Column( name = "INDEX", nullable = false )
// private int index;

	@Column( name = "NAME", nullable = false )
	private String name;

	@OneToMany( mappedBy = "menu", cascade = CascadeType.ALL, orphanRemoval = true )
	@OrderColumn( name = "INDEX" )
	private List<ApplicationMenuItem> menuItems = new ArrayList<>();

	public String getName()
	{
		return this.name;
	}

	public void setName( String name )
	{
		this.name = name;
	}

	public Desktop getDesktop()
	{
		return this.desktop;
	}

	public void setDesktop( Desktop desktop )
	{
		this.desktop = desktop;
	}

	public List<ApplicationMenuItem> getMenuItems()
	{
		return this.menuItems;
	}

	@Override
	public String toString()
	{
		StringBuilder builder = new StringBuilder();
		builder.append( "ApplicationMenu [id=" );
		builder.append( getId() );
// builder.append( ", index=" );
// builder.append( this.index );
		builder.append( ", name=" );
		builder.append( this.name );
		builder.append( "]" );
		return builder.toString();
	}

}
