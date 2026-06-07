package com.shreyash.demo.service;

import java.util.List;

import com.shreyash.demo.model.Duty;
import com.shreyash.demo.model.Employee;

public interface IEmployeeService {

	public Employee checkEmployeeLogin(String username, String password);
	public Employee registerEmployee(Employee emp);
	public String updateEmployeeProfile(Employee emp);
	public Employee getEmployeeById(Long id);
	public Employee getEmployeeByUsername(String username);
	public Employee getEmployeeByEmail(String email);
	public List<Employee> viewAllEmployees();
	
	public String updateAccountStatus(Long empid, String status);
	public List<Duty> assignedDuty(Long empid);
	
	public String generateResetToken(String email);
	public boolean validateResetToken(String token);
	public boolean changePassword(Employee employee,String oldPassword, String newPassword);
	public void updatePassword(String token, String newPassword);
	public void deleteResetToken(String token);
	public boolean isTokenExpired(String token);
}
