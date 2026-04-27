package com.example.cloudos.service;

import java.awt.Color;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.cloudos.model.Application;
import com.example.cloudos.repository.ApplicationRepository;
import com.example.cloudos.utility.Utility;

@Service
public class ApplicationService
{
	private final ApplicationRepository applicationRepository;

	public ApplicationService( ApplicationRepository applicationRepository )
	{
		this.applicationRepository = applicationRepository;
	}

	@Transactional
	public Application createApplication( String name, Color startColor, Color endColor )
	{
		if ( this.applicationRepository.findByName( name ) != null )
			throw new IllegalArgumentException( "Application with the same name already exists" );

		if ( startColor == null )
			startColor = Utility.randomColor();
		if ( endColor == null )
			endColor = Utility.randomColor();

		Application application = new Application();
		application.setName( name );
		application.setStartColor( Utility.colorToString( startColor ) );
		application.setEndColor( Utility.colorToString( endColor ) );
		return this.applicationRepository.save( application );
	}

	@Transactional( readOnly = true )
	public Application getApplication( String id )
	{
		return this.applicationRepository.findById( id ).orElse( null );
	}

	@Transactional( readOnly = true )
	public Application getApplicationByName( String name )
	{
		return this.applicationRepository.findByName( name );
	}

	@Transactional( readOnly = true )
	public List<Application> getNotUsedApplications( String userId )
	{
		return this.applicationRepository.findAllNotUsedByUser( userId );
	}

	@Transactional( readOnly = true )
	public List<Application> getAllApplications()
	{
		return this.applicationRepository.findAll();
	}

	@Transactional
	public void deleteApplication( String id )
	{
		this.applicationRepository.deleteById( id );
	}
}