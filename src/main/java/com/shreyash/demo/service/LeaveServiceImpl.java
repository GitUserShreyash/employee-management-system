package com.shreyash.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shreyash.demo.exception.EmployeeNotFoundException;
import com.shreyash.demo.exception.LeaveNotFoundException;
import com.shreyash.demo.exception.ManagerNotFoundException;
import com.shreyash.demo.model.Employee;
import com.shreyash.demo.model.Leave;
import com.shreyash.demo.model.Manager;
import com.shreyash.demo.repo.EmployeeRepository;
import com.shreyash.demo.repo.LeaveRepository;
import com.shreyash.demo.repo.ManagerRepository;

@Service
public class LeaveServiceImpl implements ILeaveService {
	
	@Autowired
	private LeaveRepository leaveRepo;
	
	@Autowired
	private EmployeeRepository employeeRepo;
	
	@Autowired
	private ManagerRepository managerRepo;

	@Override
	public Leave applyLeaveByEmployee(Leave leave, Long empid) {
		Employee emp = employeeRepo.findById(empid).orElseThrow(() ->
							new EmployeeNotFoundException(
									"Employee not found with id " + empid));
		leave.setEmployee(emp);
		leave.setStatus("PENDING");
		return leaveRepo.save(leave);
		
	}

	@Override
	public List<Leave> viewLeavesByEmployee(Long empid) {
		Employee emp = employeeRepo.findById(empid).orElseThrow(() ->
									new EmployeeNotFoundException(
											"Employee not found with id " + empid));
		
		return leaveRepo.findByEmployee(emp);
	}

	@Override
	public List<Leave> viewAllPendingLeaves() {
		return leaveRepo.findByStatus("PENDING");
	}

	@Override
	public Leave applyLeavesByManager(Leave leave, Long managerId) {
		Manager manager = managerRepo.findById(managerId).orElseThrow(()->
		 							new ManagerNotFoundException(
		 									"Manager Not Found With Id "+managerId));
		leave.setManager(manager);
		leave.setStatus("PENDING");
		return leaveRepo.save(leave);
	}

	@Override
	public List<Leave> viewLeavesByManager(Long managerId) {
		Manager manager = managerRepo.findById(managerId).orElseThrow(()->
								new ManagerNotFoundException(
										"Manager Not Found With Id "+managerId));
		return leaveRepo.findByManager(manager);
	}

	@Override
	public Leave updateLeaveStatus(Long leaveId, String status) {
		Leave leave = leaveRepo.findById(leaveId).orElseThrow(() ->
									new LeaveNotFoundException(
											"Leave Not Found With Leave Id " + leaveId));
		String updatedStatus = status.toUpperCase();
			
		if(!updatedStatus.equals("APPROVED") && !updatedStatus.equals("REJECTED")) {
			throw new IllegalArgumentException("Invalid Status");
		}
		leave.setStatus(updatedStatus);
		Leave savedLeave = leaveRepo.save(leave);
		return savedLeave;
	}

}
