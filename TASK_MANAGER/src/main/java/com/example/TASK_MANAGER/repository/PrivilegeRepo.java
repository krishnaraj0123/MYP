package com.example.TASK_MANAGER.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.TASK_MANAGER.Entity.Privilege;

@Repository


public interface PrivilegeRepo extends JpaRepository<Privilege, Long> {

	boolean existsByName(String getname);

	Optional<Privilege> findByName(String name);
	
	

}
