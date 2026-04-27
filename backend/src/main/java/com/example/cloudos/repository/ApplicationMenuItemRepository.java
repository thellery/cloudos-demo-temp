package com.example.cloudos.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.cloudos.model.ApplicationMenuItem;

@Repository
public interface ApplicationMenuItemRepository
	extends JpaRepository<ApplicationMenuItem, String>
{
	@Query( """
		SELECT ami
        FROM ApplicationMenuItem ami
		    JOIN ami.menu m
		    JOIN m.desktop d
		WHERE d.id = :desktopId AND ami.application.id = :appId
	""" )
	public Optional<ApplicationMenuItem> findByDesktopIdAndAppId( String desktopId, String appId );
}
