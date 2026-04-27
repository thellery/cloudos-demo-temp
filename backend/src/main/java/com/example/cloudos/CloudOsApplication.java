package com.example.cloudos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan( basePackages = "com.example.cloudos" )
public class CloudOsApplication
{
	public static void main( String[] args )
	{
		SpringApplication.run( CloudOsApplication.class, args );
	}
}
