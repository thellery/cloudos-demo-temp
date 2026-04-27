package com.example.cloudos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.cloudos.model.Application;

public interface ApplicationRepository
	extends JpaRepository<Application, String>
{
	public Application findByName( String name );

	@Query( """
		SELECT a
        FROM Application a
        WHERE NOT EXISTS (
            SELECT ami.application.id
            FROM User u
            JOIN u.desktop d
            JOIN d.applicationMenus m
            JOIN m.menuItems ami
            WHERE u.id = :userId AND ami.application.id = a.id
        )
        ORDER BY a.name
	""" )
	public List<Application> findAllNotUsedByUser( String userId );
}
