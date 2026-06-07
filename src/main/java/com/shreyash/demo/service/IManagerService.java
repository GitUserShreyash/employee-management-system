package com.shreyash.demo.service;

import java.util.List;

import com.shreyash.demo.model.Duty;
import com.shreyash.demo.model.Employee;
import com.shreyash.demo.model.Leave;
import com.shreyash.demo.model.Manager;

public interface IManagerService {

	public Manager checkManagerLogin(String username, String password);
	public Manager findManagerById(Long mid);
	public Manager findManagerByUsername(String username);
	public Manager findManagerByEmail(String email);
	public List<Manager> viewAllManager();
	public List<Employee> viewAllEmployee();
	public Employee updateEmployeeAccountStatus(Long eid, String status);
	public Leave updateEmployeeLeaveStatus(Long lid, String status);
	public Duty assignDutyToEmployeeByManager(Long empid, Long managerId, Duty duty);
	
	public String generateResetToken(String email);
	public boolean validateResetToken(String token);
	public boolean changePassword(Manager manager,String oldPassword, String newPassword);
	public void updatePassword(String token, String newPassword);
	public void deleteResetToken(String token);
	public boolean isTokenExpired(String token);
}
