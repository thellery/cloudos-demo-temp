package com.example.cloudos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class RouterController
{

	@RequestMapping( value =
	{
		"/login",
		"/register",
		"/invite/accept",
		"/dashboard",
// "/{path:^(?!api$).*$}",
// "/**/{path:^(?!api$).*$}"
	} )
	public String forward()
	{
		return "forward:/index.html";
	}
}
