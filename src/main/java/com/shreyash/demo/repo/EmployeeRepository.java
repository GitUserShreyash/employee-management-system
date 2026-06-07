package com.shreyash.demo.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shreyash.demo.model.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
	public List<Employee> findByNameContainingIgnoreCase(String name);
	public Employee findByUsernameAndPassword(String username, String Password);
	public Employee findByUsername(String username);
	
	public Optional<Employee> findByEmail(String email);
}
