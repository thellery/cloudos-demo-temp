package com.example.cloudos.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.cloudos.CloudOsInitializator;

@RestController
@RequestMapping( "/api/test" )
public class TestController
{
	private CloudOsInitializator initializator;

	public TestController( CloudOsInitializator initializator )
	{
		this.initializator = initializator;
	}

	@PostMapping( path = "/reinit" )
	public void reinit()
	{
		this.initializator.run();
	}
}
