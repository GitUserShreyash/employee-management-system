package com.shreyash.demo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shreyash.demo.exception.DutyNotFoundException;
import com.shreyash.demo.exception.EmployeeNotFoundException;
import com.shreyash.demo.exception.LeaveNotFoundException;
import com.shreyash.demo.exception.ManagerNotFoundException;
import com.shreyash.demo.model.Duty;
import com.shreyash.demo.model.Employee;
import com.shreyash.demo.model.Leave;
import com.shreyash.demo.model.Manager;
import com.shreyash.demo.model.ResetToken;
import com.shreyash.demo.repo.EmployeeRepository;
import com.shreyash.demo.repo.ManagerRepository;
import com.shreyash.demo.repo.ResetTokenRepository;

@Service
public class ManagerServiceImpl implements IManagerService {

	@Autowired
	private ManagerRepository managerRepo;
	
	@Autowired
	private EmployeeRepository employeeRepo;

	@Autowired
	private ResetTokenRepository tokenRepo;
	
	@Autowired
	private ILeaveService leaveService;
	
	@Autowired
	private IDutyService dutyService;
	
	@Override
	public Manager checkManagerLogin(String username, String password) {
		return managerRepo.findByUsernameAndPassword(username, password);
	}

	@Override
	public Manager findManagerById(Long mid) {
		Manager manager = managerRepo.findById(mid).orElseThrow(()->
										 new ManagerNotFoundException(
												"Manager Not Found With Id "+mid));
		return manager;
	}

	@Override
	public Manager findManagerByUsername(String username) {
		Manager manager = managerRepo.findByUsername(username);
		if(manager == null) {
			throw new ManagerNotFoundException("Manager Not Found With Username " + username);
		}
		return manager;
	}

	@Override
	public Manager findManagerByEmail(String email) {
		return managerRepo.findByEmail(email).orElseThrow(() ->
							new ManagerNotFoundException(
									"Manager Not Found With Email " + email));
	}

	@Override
	public List<Manager> viewAllManager() {
		return managerRepo.findAll();
	}

	@Override
	public List<Employee> viewAllEmployee() {
		return employeeRepo.findAll();
	}

	@Override
	public Employee updateEmployeeAccountStatus(Long eid, String status) {
		Employee emp = employeeRepo.findById(eid).orElseThrow(() ->
							new EmployeeNotFoundException(
									"Employee not found with Id " + eid));;
		if (!status.equalsIgnoreCase("ACTIVE")
		         && !status.equalsIgnoreCase("INACTIVE")
		         && !status.equalsIgnoreCase("BLOCKED")) {
		     return null;
		}
		emp.setAccountStatus(status);
		Employee savedEmp = employeeRepo.save(emp);
		return savedEmp;
	}

	@Override
	public String generateResetToken(String email) {
		managerRepo.findByEmail(email).orElseThrow(() ->
								new ManagerNotFoundException(
									"Manager Not Found With Email " + email));
		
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
	public boolean changePassword(Manager manager, String oldPassword, String newPassword) {
		if(manager.getPassword().equals(oldPassword)) {
			manager.setPassword(newPassword);
			managerRepo.save(manager);
			return true;
		}
		return false;
	}

	@Override
	public void updatePassword(String token, String newPassword) {
		Optional<ResetToken> rt = tokenRepo.findByToken(token);
		if(rt.isPresent() && !isTokenExpired(token)) {
			String email = rt.get().getEmail();
			Manager  manager = managerRepo.findByEmail(email).orElseThrow(() ->
									new ManagerNotFoundException(
											"Manager Not Found With Email " + email));
			manager.setPassword(newPassword);
			managerRepo.save(manager);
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

	@Override
	public Leave updateEmployeeLeaveStatus(Long lid, String status) {
		Leave leave = leaveService.updateLeaveStatus(lid, status);
		if(leave == null) {
			throw new LeaveNotFoundException("Leave Not Found With Leave Id " + lid);
		}
		return leave;
	}

	@Override
	public Duty assignDutyToEmployeeByManager(Long empid, Long managerId, Duty duty) {
		Duty assignedDuty = dutyService.assignDutyToEmployeeByManager(empid, managerId, duty);
		if(duty == null) {
			throw new DutyNotFoundException("Duty Not Found");
		}
		return assignedDuty;
	}
	
	
}
