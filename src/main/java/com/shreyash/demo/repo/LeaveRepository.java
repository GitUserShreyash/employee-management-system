package com.shreyash.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shreyash.demo.model.Employee;
import com.shreyash.demo.model.Leave;
import com.shreyash.demo.model.Manager;

@Repository
public interface LeaveRepository extends JpaRepository<Leave, Long> {
	public List<Leave> findByEmployee(Employee emp);
	public List<Leave> findByStatus(String status);
	public List<Leave> findByManager(Manager manager);
	
}
