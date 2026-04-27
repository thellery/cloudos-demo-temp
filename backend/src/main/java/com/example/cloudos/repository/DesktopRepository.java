package com.example.cloudos.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.cloudos.model.Desktop;

@Repository
public interface DesktopRepository
	extends JpaRepository<Desktop, String>
{
	public Optional<Desktop> findByUserId( String userId );
}
