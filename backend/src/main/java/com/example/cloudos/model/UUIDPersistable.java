package com.example.cloudos.model;

import org.hibernate.annotations.UuidGenerator;
import org.springframework.data.domain.Persistable;
import org.springframework.data.util.ProxyUtils;

import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Transient;

@MappedSuperclass
public abstract class UUIDPersistable
	implements Persistable<String>
{
	@Id
	@UuidGenerator
	private String id;

	@Override
	public String getId()
	{
		return this.id;
	}

	protected void setId( String id )
	{
		this.id = id;
	}

	@Transient // DATAJPA-622
	@Override
	public boolean isNew()
	{
		return null == getId();
	}

	@Override
	public String toString()
	{
		return String.format( "Entity of type %s with id: %s", this.getClass().getName(), getId() );
	}

	@Override
	public boolean equals( Object obj )
	{

		if ( null == obj )
		{
			return false;
		}

		if ( this == obj )
		{
			return true;
		}

		if ( !getClass().equals( ProxyUtils.getUserClass( obj ) ) )
		{
			return false;
		}

		UUIDPersistable that = (UUIDPersistable) obj;

		return this.getId() != null && this.getId().equals( that.getId() );
	}

	@Override
	public int hashCode()
	{

		int hashCode = 17;

		hashCode += null == getId() ? 0 : getId().hashCode() * 31;

		return hashCode;
	}
}
