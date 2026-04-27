package com.example.cloudos.service;

import java.util.List;

import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Hibernate;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.cloudos.model.Application;
import com.example.cloudos.model.ApplicationMenu;
import com.example.cloudos.model.ApplicationMenuItem;
import com.example.cloudos.model.Desktop;
import com.example.cloudos.repository.ApplicationMenuItemRepository;
import com.example.cloudos.repository.ApplicationMenuRepository;
import com.example.cloudos.repository.ApplicationRepository;
import com.example.cloudos.repository.DesktopRepository;

@Service
public class DesktopService
{
	private final DesktopRepository desktopRepository;
	private final ApplicationMenuRepository applicationMenuRepository;
	private final ApplicationMenuItemRepository applicationMenuItemRepository;
	private final ApplicationRepository applicationRepository;

	public DesktopService(
		DesktopRepository desktopRepository,
		ApplicationMenuRepository applicationMenuRepository,
		ApplicationMenuItemRepository applicationMenuItemRepository,
		ApplicationRepository applicationRepository )
	{
		this.desktopRepository = desktopRepository;
		this.applicationMenuRepository = applicationMenuRepository;
		this.applicationMenuItemRepository = applicationMenuItemRepository;
		this.applicationRepository = applicationRepository;
	}

	@Transactional( readOnly = true )
	public Desktop getDesktopByUserId( String userId )
	{
		return this.desktopRepository.findByUserId( userId ).orElse( null );
	}

	protected Desktop getDesktopByUserIdOrThrow( String userId )
	{
		return this.desktopRepository.findByUserId( userId )
			.orElseThrow( () -> new AccessDeniedException( "No desktop found for the user" ) );
	}

	@Transactional( readOnly = true )
	public List<ApplicationMenu> getFullFetchedApplicationMenusByUserId( String userId )
	{
		Desktop desktop = getDesktopByUserIdOrThrow( userId );
		Hibernate.initialize( desktop.getApplicationMenus() );
		for ( ApplicationMenu menu : desktop.getApplicationMenus() )
		{
			Hibernate.initialize( menu.getMenuItems() );
			for ( ApplicationMenuItem item : menu.getMenuItems() )
			{
				Hibernate.initialize( item.getApplication() );
			}
		}

		return desktop.getApplicationMenus();
	}

	@Transactional( readOnly = true )
	public List<Application> getNotUsedApplicationsByUserId( String userId )
	{
		return this.applicationRepository.findAllNotUsedByUser( userId );
	}

	@Transactional( readOnly = true )
	public ApplicationMenu getApplicationMenuByName( String userId, String name )
	{
		Desktop desktop = getDesktopByUserIdOrThrow( userId );
		return this.applicationMenuRepository.findByDesktopIdAndName( desktop.getId(), name ).orElse( null );
	}

	@Transactional( readOnly = true )
	public String generateNewApplicationMenuName( String userId )
	{
		Desktop desktop = getDesktopByUserIdOrThrow( userId );
		int index = desktop.getApplicationMenus().size() + 1;
		String name;
		do
		{
			name = "New Menu " + index++;
		}
		while ( this.applicationMenuRepository.findByDesktopIdAndName( desktop.getId(), name ).isPresent() );
		return name;
	}

	@Transactional( readOnly = true )
	public boolean isApplicationMenuOwnedByUser( String menuId, String userId )
	{
		Desktop desktop = getDesktopByUserIdOrThrow( userId );
		ApplicationMenu menu = this.applicationMenuRepository.findById( menuId ).orElse( null );
		return menu != null && menu.getDesktop() != null && !ObjectUtils.notEqual( menu.getDesktop().getId(), desktop.getId() );
	}

	@Transactional
	public ApplicationMenu createApplicationMenu( String userId, String name )
	{
		Desktop desktop = getDesktopByUserIdOrThrow( userId );

		if ( StringUtils.isBlank( name ) )
		{
			int index = desktop.getApplicationMenus().size() + 1;
			do
			{
				name = "New Menu " + index++;
			}
			while ( this.applicationMenuRepository.findByDesktopIdAndName( desktop.getId(), name ).isPresent() );
		}
		else
		{
			if ( this.applicationMenuRepository.findByDesktopIdAndName( desktop.getId(), name ).isPresent() )
				throw new IllegalArgumentException( "Application menu with the same name already exists" );
		}

		ApplicationMenu applicationMenu = new ApplicationMenu();
		applicationMenu.setDesktop( desktop );
		applicationMenu.setName( name );
		applicationMenu = this.applicationMenuRepository.save( applicationMenu );

		desktop.getApplicationMenus().add( 0, applicationMenu );
		this.desktopRepository.save( desktop );

		return applicationMenu;
	}

	@Transactional
	public ApplicationMenu renameApplicationMenu( String menuId, String newName )
	{
		if ( StringUtils.isBlank( newName ) )
			throw new IllegalArgumentException( "New name cannot be blank" );

		ApplicationMenu applicationMenu = this.applicationMenuRepository.findById( menuId ).orElse( null );
		if ( applicationMenu == null )
			throw new IllegalArgumentException( "Application menu does not exist" );

		if ( newName.equals( applicationMenu.getName() ) )
			return applicationMenu;

		Desktop desktop = applicationMenu.getDesktop();
		if ( this.applicationMenuRepository.findByDesktopIdAndName( desktop.getId(), newName ).isPresent() )
			throw new IllegalArgumentException( "Application menu with the same name already exists" );

		applicationMenu.setName( newName );
		return this.applicationMenuRepository.save( applicationMenu );
	}

	@Transactional
	public void deleteApplicationMenu( String menuId )
	{
		ApplicationMenu applicationMenu = this.applicationMenuRepository.findById( menuId ).orElse( null );
		if ( applicationMenu == null )
			throw new IllegalArgumentException( "Application menu does not exist" );
		Desktop desktop = applicationMenu.getDesktop();
		desktop.getApplicationMenus().remove( applicationMenu );
	}

	@Transactional
	public ApplicationMenuItem getApplicationMenuItem( String userId, String appId )
	{
		Desktop desktop = getDesktopByUserIdOrThrow( userId );
		return this.applicationMenuItemRepository.findByDesktopIdAndAppId( desktop.getId(), appId ).orElse( null );
	}

	@Transactional
	public ApplicationMenuItem createApplicationMenuItem( String menuId, String appId )
	{
		Application application = this.applicationRepository.findById( appId )
			.orElseThrow( () -> new IllegalArgumentException( "Application does not exist" ) );
		ApplicationMenu applicationMenu = this.applicationMenuRepository.findById( menuId )
			.orElseThrow( () -> new IllegalArgumentException( "Application menu does not exist" ) );
		Desktop desktop = applicationMenu.getDesktop();
		this.applicationMenuItemRepository.findByDesktopIdAndAppId( desktop.getId(), application.getId() )
			.ifPresent( ( menu ) -> new IllegalArgumentException( "Application is already in the desktop" ) );

		ApplicationMenuItem applicationMenuItem = new ApplicationMenuItem();
		applicationMenuItem.setMenu( applicationMenu );
		applicationMenuItem.setApplication( application );
		applicationMenuItem = this.applicationMenuItemRepository.save( applicationMenuItem );

		applicationMenu.getMenuItems().add( applicationMenuItem );
		this.applicationMenuRepository.save( applicationMenu );

		return applicationMenuItem;
	}

	@Transactional
	public void deleteApplicationMenuItem( String menuId, String appId )
	{
		Application application = this.applicationRepository.findById( appId )
			.orElseThrow( () -> new IllegalArgumentException( "Application does not exist" ) );
		ApplicationMenu applicationMenu = this.applicationMenuRepository.findById( menuId )
			.orElseThrow( () -> new IllegalArgumentException( "Application menu does not exist" ) );
		Desktop desktop = applicationMenu.getDesktop();
		this.applicationMenuItemRepository.findByDesktopIdAndAppId( desktop.getId(), application.getId() )
			.ifPresent( ( menu ) -> new IllegalArgumentException( "Application is already in the desktop" ) );

		ApplicationMenuItem applicationMenuItem = this.applicationMenuItemRepository.findByDesktopIdAndAppId( desktop.getId(), application.getId() ).orElse( null );
		if ( applicationMenuItem == null )
			throw new IllegalArgumentException( "Application is not in the desktop" );

		applicationMenu.getMenuItems().remove( applicationMenuItem );
		this.applicationMenuRepository.save( applicationMenu );
	}

	@Transactional
	public void moveApplication( String srcMenuId, String dstMenuId, int srcAppIndex, int dstAppIndex )
	{
		ApplicationMenu srcApplicationMenu = this.applicationMenuRepository.findById( srcMenuId )
			.orElseThrow( () -> new IllegalArgumentException( "Source Application menu does not exist" ) );
		ApplicationMenu dstApplicationMenu = this.applicationMenuRepository.findById( dstMenuId )
			.orElseThrow( () -> new IllegalArgumentException( "Destination Application menu does not exist" ) );
		if ( !srcApplicationMenu.getDesktop().getId().equals( dstApplicationMenu.getDesktop().getId() ) )
			throw new IllegalArgumentException( "Source and destination application menus do not belong to the same desktop" );

		List<ApplicationMenuItem> srcMenuItems = srcApplicationMenu.getMenuItems();
		List<ApplicationMenuItem> dstMenuItems = dstApplicationMenu.getMenuItems();

		if ( srcAppIndex < 0 || srcAppIndex >= srcMenuItems.size() )
			throw new IllegalArgumentException( "Source index is out of bounds" );
		if ( dstAppIndex < 0 || dstAppIndex > dstMenuItems.size() )
			throw new IllegalArgumentException( "Destination index is out of bounds" );

		if ( srcApplicationMenu.getId().equals( dstApplicationMenu.getId() ) )
		{
			if ( srcAppIndex == dstAppIndex )
				return;

			dstMenuItems.add( dstAppIndex, srcMenuItems.remove( srcAppIndex ) );
			this.applicationMenuRepository.save( srcApplicationMenu );
		}
		else
		{
			ApplicationMenuItem menuItem = srcMenuItems.remove( srcAppIndex );
			menuItem.setMenu( dstApplicationMenu );
			dstMenuItems.add( dstAppIndex, menuItem );

			this.applicationMenuRepository.save( srcApplicationMenu );
			this.applicationMenuRepository.save( dstApplicationMenu );
		}
	}

	public void moveApplicationMenu( String userId, int srcIndex, int dstIndex )
	{
		Desktop desktop = getDesktopByUserIdOrThrow( userId );
		List<ApplicationMenu> applicationMenus = desktop.getApplicationMenus();

		if ( srcIndex < 0 || srcIndex >= applicationMenus.size() )
			throw new IllegalArgumentException( "Source index is out of bounds" );
		if ( dstIndex < 0 || dstIndex > applicationMenus.size() )
			throw new IllegalArgumentException( "Destination index is out of bounds" );

		applicationMenus.add( dstIndex, applicationMenus.remove( srcIndex ) );
		this.desktopRepository.save( desktop );
	}
}
