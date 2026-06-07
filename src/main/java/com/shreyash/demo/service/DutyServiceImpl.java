package com.shreyash.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shreyash.demo.exception.AdminNotFoundException;
import com.shreyash.demo.exception.EmployeeNotFoundException;
import com.shreyash.demo.exception.ManagerNotFoundException;
import com.shreyash.demo.model.Admin;
import com.shreyash.demo.model.Duty;
import com.shreyash.demo.model.Employee;
import com.shreyash.demo.model.Manager;
import com.shreyash.demo.repo.AdminRepository;
import com.shreyash.demo.repo.DutyRepository;
import com.shreyash.demo.repo.EmployeeRepository;
import com.shreyash.demo.repo.ManagerRepository;

@Service
public class DutyServiceImpl implements IDutyService {
	
	@Autowired
	private EmployeeRepository employeeRepo;
	
	@Autowired
	private ManagerRepository managerRepo;
	
	@Autowired
	private AdminRepository adminRepo;

	@Autowired
	private DutyRepository dutyRepo;
	
	@Override
	public Duty assignDutyToEmployeeByAdmin(Long empid, Integer adminId, Duty duty) {
		Employee emp = employeeRepo.findById(empid).orElseThrow(() ->
							new EmployeeNotFoundException(
									"Employee Not Found With Id "+ empid));
		Admin admin = adminRepo.findById(adminId).orElseThrow(() ->
							new AdminNotFoundException(
									"Admin Not Found With Id "+ adminId));
		
		duty.setEmployee(emp);
		duty.setManager(null);
		duty.setAssignedByAdmin(admin);
		return dutyRepo.save(duty);
	}

	@Override
	public Duty assignDutyToManagerByAdmin(Long managerId, Integer adminId, Duty duty) {
		Manager manager = managerRepo.findById(managerId).orElseThrow(()->
		 					new ManagerNotFoundException(
		 								"Manager Not Found With Id "+managerId));
		Admin admin = adminRepo.findById(adminId).orElseThrow(() ->
							new AdminNotFoundException(
										"Admin Not Found With Id "+ adminId));
		duty.setEmployee(null);
		duty.setManager(manager);
		duty.setAssignedByAdmin(admin);
		return dutyRepo.save(duty);
	}

	@Override
	public Duty assignDutyToEmployeeByManager(Long empid, Long managerId, Duty duty) {
		Employee emp = employeeRepo.findById(empid).orElseThrow(() ->
							new EmployeeNotFoundException(
										"Employee Not Found With Id "+ empid));
		Manager manager = managerRepo.findById(managerId).orElseThrow(()->
							new ManagerNotFoundException(
										"Manager Not Found With Id "+managerId));
		
		duty.setEmployee(emp);
		duty.setAssignedByAdmin(null);
		duty.setAssignedByManager(manager);
		return dutyRepo.save(duty);
	}

	@Override
	public List<Duty> viewAllDutiesOfEmployee(Long empid) {
		Employee emp = employeeRepo.findById(empid).orElseThrow(() ->
							new EmployeeNotFoundException(
										"Employee Not Found With Id "+ empid));
		return dutyRepo.findByEmployee(emp);
	}

	@Override
	public List<Duty> viewDutiesAssignedByManager(Long managerId) {
		Manager manager = managerRepo.findById(managerId).orElseThrow(()->
								new ManagerNotFoundException(
										"Manager Not Found With Id "+managerId));
		return dutyRepo.findByAssignedByManager(manager);
	}

	@Override
	public List<Duty> viewDutiesAssignedByAdmin(Integer adminId) {
		Admin admin = adminRepo.findById(adminId).orElseThrow(() ->
							new AdminNotFoundException(
									"Admin Not Found With Id "+ adminId));
		return dutyRepo.findByAssignedByAdmin(admin);
	}

	@Override
	public List<Duty> viewAllDutiesOfManager(Long managerId) {
		Manager manager = managerRepo.findById(managerId).orElseThrow(()->
								new ManagerNotFoundException(
										"Manager Not Found With Id "+managerId));
		return dutyRepo.findByManager(manager);
	}

}
