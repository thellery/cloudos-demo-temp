package com.example.cloudos.data.desktop;

import java.util.List;

public class DesktopMenuData
{
	private List<ApplicationMenuData> applicationMenus;

	public DesktopMenuData()
	{
		super();
	}

	public DesktopMenuData( List<ApplicationMenuData> applicationMenus )
	{
		super();
		this.applicationMenus = applicationMenus;
	}

	public List<ApplicationMenuData> getApplicationMenus()
	{
		return this.applicationMenus;
	}

	public void setApplicationMenus( List<ApplicationMenuData> applicationMenus )
	{
		this.applicationMenus = applicationMenus;
	}
}
