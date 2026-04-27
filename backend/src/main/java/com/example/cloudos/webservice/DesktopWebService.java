package com.example.cloudos.webservice;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import com.example.cloudos.data.desktop.ApplicationData;
import com.example.cloudos.data.desktop.ApplicationMenuData;
import com.example.cloudos.data.desktop.DesktopMenuData;
import com.example.cloudos.model.Application;
import com.example.cloudos.model.ApplicationMenu;
import com.example.cloudos.model.ApplicationMenuItem;
import com.example.cloudos.model.Desktop;
import com.example.cloudos.model.User;
import com.example.cloudos.service.DesktopService;
import com.example.cloudos.service.UserService;

@Service
public class DesktopWebService
	extends ProtectedWebService
{
	private final DesktopService desktopService;

	public DesktopWebService( UserService userService, DesktopService desktopService )
	{
		super( userService );
		this.desktopService = desktopService;
	}

	protected User getDesktopUser()
	{
		User user = getCurrentUser();
		assertUserOwnedDesktop( user );
		return user;
	}

	protected void assertUserOwnedDesktop( User user )
	{
		Desktop desktop = this.desktopService.getDesktopByUserId( user.getId() );
		if ( desktop == null )
			throw new AccessDeniedException( "User does not have access to a desktop" );
	}

	protected void assertUserOwnedApplicationMenu( User user, String menuId )
	{
		if ( !this.desktopService.isApplicationMenuOwnedByUser( menuId, user.getId() ) )
			throw new AccessDeniedException( "User does not have access to the application menu with id: " + menuId );
	}

	public DesktopMenuData getDesktopMenu()
	{
		User user = getDesktopUser();
		List<ApplicationMenu> applicationMenus = this.desktopService.getFullFetchedApplicationMenusByUserId( user.getId() );

		DesktopMenuData result = new DesktopMenuData();
		List<ApplicationMenuData> resultMenus = new ArrayList<>();

		for ( ApplicationMenu appMenu : applicationMenus )
		{
			ApplicationMenuData resultMenu = new ApplicationMenuData();
			resultMenu.setId( appMenu.getId() );
			resultMenu.setName( appMenu.getName() );

			List<ApplicationData> resultApps = new ArrayList<>();
			for ( ApplicationMenuItem appMenuItem : appMenu.getMenuItems() )
			{
				Application app = appMenuItem.getApplication();

				ApplicationData resultApp = new ApplicationData();
				resultApp.setId( app.getId() );
				resultApp.setName( app.getName() );
				resultApp.setStartColor( app.getStartColor() );
				resultApp.setEndColor( app.getEndColor() );

				resultApps.add( resultApp );
			}
			resultMenu.setApplications( resultApps );
			resultMenus.add( resultMenu );
		}
		result.setApplicationMenus( resultMenus );

		return result;
	}

	public List<ApplicationData> getDesktopNotUsedApps()
	{
		User user = getDesktopUser();
		List<Application> applications = this.desktopService.getNotUsedApplicationsByUserId( user.getId() );

		List<ApplicationData> result = new ArrayList<>();
		for ( Application app : applications )
		{
			ApplicationData resultApp = new ApplicationData();
			resultApp.setId( app.getId() );
			resultApp.setName( app.getName() );
			resultApp.setStartColor( app.getStartColor() );
			resultApp.setEndColor( app.getEndColor() );

			result.add( resultApp );
		}
		return result;
	}

	public void deleteApplicationMenu( String menuId )
	{
		User user = getDesktopUser();
		assertUserOwnedApplicationMenu( user, menuId );
		this.desktopService.deleteApplicationMenu( menuId );
	}

	public ApplicationMenuData createApplicationMenu( String name )
	{
		User user = getDesktopUser();
		ApplicationMenu menu = this.desktopService.createApplicationMenu( user.getId(), name );

		ApplicationMenuData result = new ApplicationMenuData();
		result.setId( menu.getId() );
		result.setName( menu.getName() );
		return result;
	}

	public void renameApplicationMenu( String menuId, String name )
	{
		User user = getDesktopUser();
		assertUserOwnedApplicationMenu( user, menuId );
		this.desktopService.renameApplicationMenu( menuId, name );
	}

	public void addApplicationMenuItem( String menuId, String appId )
	{
		User user = getDesktopUser();
		assertUserOwnedApplicationMenu( user, menuId );
		this.desktopService.createApplicationMenuItem( menuId, appId );
	}

	public void removeApplicationMenuItem( String menuId, String appId )
	{
		User user = getDesktopUser();
		assertUserOwnedApplicationMenu( user, menuId );
		this.desktopService.deleteApplicationMenuItem( menuId, appId );
	}

	public void moveApplicationMenuItem( String srcMenuId, String dstMenuId, int srcIndex, int dstIndex )
	{
		User user = getDesktopUser();
		assertUserOwnedApplicationMenu( user, srcMenuId );
		assertUserOwnedApplicationMenu( user, dstMenuId );
		this.desktopService.moveApplication( srcMenuId, dstMenuId, srcIndex, dstIndex );
	}

	public void moveApplicationMenu( int srcIndex, int dstIndex )
	{
		User user = getDesktopUser();
		this.desktopService.moveApplicationMenu( user.getId(), srcIndex, dstIndex );

	}
}
