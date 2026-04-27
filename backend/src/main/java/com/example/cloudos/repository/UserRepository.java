package com.example.cloudos.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.cloudos.model.User;

@Repository
public interface UserRepository
	extends JpaRepository<User, String>
{
	public Optional<User> findByEmail( String email );
}
