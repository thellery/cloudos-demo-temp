package com.example.cloudos.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.cloudos.data.desktop.ApplicationData;
import com.example.cloudos.data.desktop.ApplicationMenuData;
import com.example.cloudos.data.desktop.DesktopMenuData;
import com.example.cloudos.webservice.DesktopWebService;

@RestController
@RequestMapping( "/api/desktop" )
public class DesktopController
{
	private DesktopWebService service;

	public DesktopController( DesktopWebService service )
	{
		this.service = service;
	}

	@GetMapping( path = "/menu" )
	public DesktopMenuData getDesktopMenu()
	{
		return this.service.getDesktopMenu();
	}

	@GetMapping( path = "/apps" )
	public List<ApplicationData> getDesktopNotUsedApplications()
	{
		return this.service.getDesktopNotUsedApps();
	}

	@DeleteMapping( path = "/menu/{menuId}" )
	public void deleteApplicationMenu( @PathVariable String menuId )
	{
		this.service.deleteApplicationMenu( menuId );
	}

	@PostMapping( path = "/menu/" )
	public ApplicationMenuData createApplicationMenu( @RequestParam( required = false ) String name )
	{
		return this.service.createApplicationMenu( name );
	}

	@PatchMapping( path = "/menu/{menuId}" )
	public void renameApplicationMenu( @PathVariable String menuId, @RequestParam String name )
	{
		this.service.renameApplicationMenu( menuId, name );
	}

	@PostMapping( path = "/menu/move" )
	public void moveApplicationMenu( @RequestParam int srcIndex, @RequestParam int dstIndex )
	{
		this.service.moveApplicationMenu( srcIndex, dstIndex );
	}

	@PostMapping( path = "/menu/{menuId}/app/{appId}" )
	public void addApplicationToMenu( @PathVariable String menuId, @PathVariable String appId )
	{
		this.service.addApplicationMenuItem( menuId, appId );
	}

	@DeleteMapping( path = "/menu/{menuId}/app/{appId}" )
	public void removeApplicationToMenu( @PathVariable String menuId, @PathVariable String appId )
	{
		this.service.removeApplicationMenuItem( menuId, appId );
	}

	@PostMapping( path = "/menu/moveapp" )
	public void moveApplicationInMenu( @RequestParam String srcMenuId, @RequestParam String dstMenuId, @RequestParam int srcIndex, @RequestParam int dstIndex )
	{
		this.service.moveApplicationMenuItem( srcMenuId, dstMenuId, srcIndex, dstIndex );
	}
}
