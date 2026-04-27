package com.example.cloudos.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.cloudos.model.UserInvitation;

@Repository
public interface UserInvitationRepository
	extends JpaRepository<UserInvitation, String>
{
	public Optional<UserInvitation> findByUserIdAndEmail( String userId, String email );

	public List<UserInvitation> findByUserIdOrderByCreationTimeDesc( String userId );

}
