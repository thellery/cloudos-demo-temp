package com.example.cloudos.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.cloudos.model.ApplicationMenu;

@Repository
public interface ApplicationMenuRepository
	extends JpaRepository<ApplicationMenu, String>
{
	public Optional<ApplicationMenu> findByDesktopIdAndName( String id, String name );
}
