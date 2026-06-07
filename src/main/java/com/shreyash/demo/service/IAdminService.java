package com.shreyash.demo.service;

import java.util.List;

import com.shreyash.demo.model.Admin;
import com.shreyash.demo.model.Duty;
import com.shreyash.demo.model.Employee;
import com.shreyash.demo.model.Leave;
import com.shreyash.demo.model.Manager;

public interface IAdminService {
	
	public Admin adminRegister(Admin admin);
	public Admin checkAdminLogin(String username,String password);
	public Manager addManager(Manager manager);
	
	public String deleteEmployee(Long id);
	public String deleteManager(Long id);
	
	public List<Employee> viewAllEmployees();
	public List<Manager> viewAllManagers();
	
	public long getManagerCount();
	public long getEmployeeCount();
	
	public Duty assignDutyToManager(Duty duty, Long managerId, Integer adminId);
	public Duty assignDutyToEmployee(Duty duty, Long employeeId, Integer adminId);
	
	public List<Leave> viewAllLeaveApplications();
	
	public Admin getAdminByUsername(String username);
	public Employee updateEmployeeAccountStatus(Long eid, String status);
}
