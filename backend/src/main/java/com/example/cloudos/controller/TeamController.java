package com.example.cloudos.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.cloudos.data.system.UserData;
import com.example.cloudos.data.system.UserInvitationData;
import com.example.cloudos.webservice.AccountWebService;

@RestController
@RequestMapping( "/api/team" )
public class TeamController
{
	private AccountWebService service;

	public TeamController( AccountWebService service )
	{
		this.service = service;
	}

	@GetMapping( path = "/user/" )
	public List<UserData> getTeamUsers()
	{
		return this.service.getInvitedUsers();
	}

	@GetMapping( path = "/invitation/" )
	public List<UserInvitationData> getInvitations()
	{
		return this.service.getInvitations();
	}

	@PostMapping( path = "/invitation/" )
	public UserInvitationData createInvitation( @RequestParam String email )
	{
		return this.service.createInvitation( email );
	}
}
