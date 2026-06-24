package com.backend.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backend.Entity.User;

public interface UserRepository extends JpaRepository<User,Long>{
	
		Optional<User>findByUsername(String userName) ;
}
