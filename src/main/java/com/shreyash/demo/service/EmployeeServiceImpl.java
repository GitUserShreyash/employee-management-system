package com.shreyash.demo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shreyash.demo.exception.EmailAlreadyExistsException;
import com.shreyash.demo.exception.EmployeeNotFoundException;
import com.shreyash.demo.model.Duty;
import com.shreyash.demo.model.Employee;
import com.shreyash.demo.model.ResetToken;
import com.shreyash.demo.repo.DutyRepository;
import com.shreyash.demo.repo.EmployeeRepository;
import com.shreyash.demo.repo.ResetTokenRepository;

@Service
public class EmployeeServiceImpl implements IEmployeeService {

	@Autowired
	private EmployeeRepository employeeRepo;
	
	@Autowired
	private DutyRepository dutyRepo;
	
	@Autowired
	private ResetTokenRepository tokenRepo;
	
	private Long generateRandomId() {
		Random random = new Random();
		return 1000+random.nextLong(9000);
	}

	private String generateRandomPassword(int length) {
		String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		String lower = "abcdefghijklmnopqrstuvwxyz";
		String digits = "0123456789";
		String special = "~!@#$%^&*";
		String combined = upper+lower+digits+special;
		
		StringBuilder sb = new StringBuilder();
		Random random = new Random();
		
		sb.append(upper.charAt(random.nextInt(upper.length())));
		sb.append(lower.charAt(random.nextInt(lower.length())));
		sb.append(digits.charAt(random.nextInt(digits.length())));
		sb.append(special.charAt(random.nextInt(special.length())));
		
		for (int i = 4; i < length; i++) {
			sb.append(combined.charAt(random.nextInt(combined.length())));
		}
		
		return sb.toString();
	}
	
	@Override
	public Employee checkEmployeeLogin(String username, String password) {
		return employeeRepo.findByUsernameAndPassword(username, password);
	}

	@Override
	public Employee registerEmployee(Employee emp) {
		emp.setId(generateRandomId());
		emp.setAccountStatus("PENDING");
		emp.setPassword(generateRandomPassword(8));
		
		if(employeeRepo.findByEmail(emp.getEmail())!=null) {
			throw new EmailAlreadyExistsException("Email Already Exists");
		}
		return employeeRepo.save(emp);
	}

	@Override
	public String updateEmployeeProfile(Employee emp) {
		employeeRepo.save(emp);
		return "Employee updated successfully";
	}

	@Override
	public Employee getEmployeeById(Long id) {
		return employeeRepo.findById(id).orElseThrow(() ->
        			new EmployeeNotFoundException(
        					"Employee not found with id " + id));
	}

	@Override
	public Employee getEmployeeByUsername(String username) {
		Employee employee = employeeRepo.findByUsername(username);
		if(employee == null) {
	        throw new EmployeeNotFoundException(
	                "Employee not found with username: " + username);
	    }
		return employee;
	}

	@Override
	public Employee getEmployeeByEmail(String email) {
		return employeeRepo.findByEmail(email).orElseThrow(() ->
						new EmployeeNotFoundException(
								"Employee not found with email " + email));
	}

	@Override
	public List<Employee> viewAllEmployees() {
		return employeeRepo.findAll();
	}

	@Override
	public String updateAccountStatus(Long empid, String status) {
		Employee emp = employeeRepo.findById(empid).orElseThrow(() ->
							new EmployeeNotFoundException(
									"Employee not found with id " + empid));
		
		emp.setAccountStatus(status);
		employeeRepo.save(emp);
		
		return "Employee Account Status updated to "+status+" Successfully";
	}

	@Override
	public List<Duty> assignedDuty(Long empid) {
		Employee emp = employeeRepo.findById(empid).orElseThrow(() ->
							new EmployeeNotFoundException(
									"Employee not found with id " + empid));
		
		return dutyRepo.findByEmployee(emp);
	}

	@Override
	public String generateResetToken(String email) {
		employeeRepo.findByEmail(email).orElseThrow(() ->
					new EmployeeNotFoundException(
									"Employee not found with email " + email));
		String token = UUID.randomUUID().toString();
		ResetToken rt = new ResetToken();
		rt.setToken(token);
		rt.setEmail(email);
		rt.setCreatedAt(LocalDateTime.now());
		rt.setExpiresAt(LocalDateTime.now().plusMinutes(5));//token expires in 5 minutes
		tokenRepo.save(rt);
			
		return token;
	}

	@Override
	public boolean validateResetToken(String token) {
		Optional<ResetToken> rt = tokenRepo.findByToken(token);
		return rt.isPresent()&&!isTokenExpired(token);
	}

	@Override
	public boolean changePassword(Employee employee, String oldPassword, String newPassword) {
		if(employee.getPassword().equals(oldPassword)) {
			employee.setPassword(newPassword);
			employeeRepo.save(employee);
			return true;
		}
		return false;
	}

	@Override
	public void updatePassword(String token, String newPassword) {
		Optional<ResetToken> rt = tokenRepo.findByToken(token);
		if(rt.isPresent() && !isTokenExpired(token)) {
			String email = rt.get().getEmail();
			Employee  employee = employeeRepo.findByEmail(email).orElseThrow(() ->
									new EmployeeNotFoundException(
											"Employee not found with email " + email));
			employee.setPassword(newPassword);
			employeeRepo.save(employee);
			deleteResetToken(token);
			
		}
	}

	@Override
	public void deleteResetToken(String token) {
		tokenRepo.deleteByToken(token);
	}

	@Override
	public boolean isTokenExpired(String token) {
		Optional<ResetToken> rt = tokenRepo.findByToken(token);
		if(rt.isPresent()) {
			return rt.get().getExpiresAt().isBefore(LocalDateTime.now());
		}
		return true;
	}
	
}
