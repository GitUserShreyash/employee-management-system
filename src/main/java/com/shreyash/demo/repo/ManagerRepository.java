package com.shreyash.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shreyash.demo.model.Manager;
import java.util.Optional;


@Repository
public interface ManagerRepository extends JpaRepository<Manager, Long> {
	public Manager findByUsernameAndPassword(String username, String Password);
	public Manager findByUsername(String username);
	
	public Optional<Manager> findByEmail(String email);
}
