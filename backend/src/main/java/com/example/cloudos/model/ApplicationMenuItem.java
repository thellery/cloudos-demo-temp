package com.example.cloudos.model;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table( name = "APPLICATION_MENU_ITEM" )
public class ApplicationMenuItem
	extends UUIDPersistable
{
	@ManyToOne
	@JoinColumn( name = "MENU_ID", nullable = false )
	private ApplicationMenu menu;

// @Column( name = "INDEX", nullable = false )
// private int index;

	@ManyToOne
	@JoinColumn( name = "APPLICATION_ID", nullable = false )
	@OnDelete( action = OnDeleteAction.CASCADE )
	private Application application;

	public ApplicationMenu getMenu()
	{
		return this.menu;
	}

	public void setMenu( ApplicationMenu menu )
	{
		this.menu = menu;
	}

// public int getIndex()
// {
// return this.index;
// }

	public Application getApplication()
	{
		return this.application;
	}

	public void setApplication( Application application )
	{
		this.application = application;
	}

	@Override
	public String toString()
	{
		StringBuilder builder = new StringBuilder();
		builder.append( "ApplicationMenuItem [id=" );
		builder.append( getId() );
		builder.append( ", menu=" );
		builder.append( (this.menu != null) ? this.menu.getId() : null );
// builder.append( ", index=" );
// builder.append( this.index );
		builder.append( ", application=" );
		builder.append( (this.application != null) ? this.application.getId() : null );
		builder.append( "]" );
		return builder.toString();
	}

}
