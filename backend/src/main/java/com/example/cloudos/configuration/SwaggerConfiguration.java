package com.example.cloudos.configuration;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class SwaggerConfiguration
{

	@Bean
	public OpenAPI customOpenAPI()
	{
		return new OpenAPI()
			.addSecurityItem( new SecurityRequirement().addList( "bearerAuth" ) )
			.components( new Components()
				.addSecuritySchemes( "bearerAuth",
					new SecurityScheme()
						.name( "bearerAuth" )
						.type( SecurityScheme.Type.HTTP )
						.scheme( "bearer" )
						.bearerFormat( "JWT" ) ) )
			.info( new Info().title( "AgileXpert Cloud OS Demo" )
				.description( "API documentation" )
				.version( "1.0" ) );
	}

	@Bean
	public GroupedOpenApi customGroupedOpenApi()
	{
		return GroupedOpenApi.builder()
			.group( "API" )
			.packagesToScan( "com.example.cloudos.controller" )
			.pathsToMatch( "/api/**" )
			.build();
	}
}