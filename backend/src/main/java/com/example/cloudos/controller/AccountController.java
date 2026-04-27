package com.example.cloudos.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.cloudos.data.system.AccountData;
import com.example.cloudos.data.system.ModifyAccountRequest;
import com.example.cloudos.webservice.AccountWebService;

@RestController
@RequestMapping( "/api/account" )
public class AccountController
{
	private AccountWebService service;

	public AccountController( AccountWebService service )
	{
		this.service = service;
	}

	@GetMapping( path = "" )
	public AccountData getAccount()
	{
		return this.service.getAccount();
	}

	@PutMapping( path = "" )
	public AccountData modifyAccount( @RequestBody ModifyAccountRequest request )
	{
		this.service.modifyAccount( request.getFullName(), request.getEmail() );
		return this.service.getAccount();
	}

	@DeleteMapping( path = "" )
	public void deleteAccount()
	{
		this.service.deleteAccount();
	}
}
