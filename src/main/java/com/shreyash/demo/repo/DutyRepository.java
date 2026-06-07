package com.shreyash.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shreyash.demo.model.Admin;
import com.shreyash.demo.model.Duty;
import com.shreyash.demo.model.Employee;
import com.shreyash.demo.model.Manager;

@Repository
public interface DutyRepository extends JpaRepository<Duty, Long> {

	public List<Duty> findByEmployee(Employee emp);
	public List<Duty> findByManager(Manager manager);
	
	public List<Duty> findByAssignedByManager(Manager manager);
	public List<Duty> findByAssignedByAdmin(Admin admin);
}
