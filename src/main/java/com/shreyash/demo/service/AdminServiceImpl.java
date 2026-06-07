package com.shreyash.demo.service;

import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shreyash.demo.exception.AdminNotFoundException;
import com.shreyash.demo.exception.EmployeeNotFoundException;
import com.shreyash.demo.exception.ManagerNotFoundException;
import com.shreyash.demo.model.Admin;
import com.shreyash.demo.model.Duty;
import com.shreyash.demo.model.Employee;
import com.shreyash.demo.model.Leave;
import com.shreyash.demo.model.Manager;
import com.shreyash.demo.repo.AdminRepository;
import com.shreyash.demo.repo.EmployeeRepository;
import com.shreyash.demo.repo.LeaveRepository;
import com.shreyash.demo.repo.ManagerRepository;

@Service
public class AdminServiceImpl implements IAdminService {

	@Autowired
	private AdminRepository adminRepo;
	
	@Autowired
	private ManagerRepository managerRepo;
	
	@Autowired
	private IEmailService emailService;
	
	@Autowired
	private EmployeeRepository employeeRepo;
	
	@Autowired
	private LeaveRepository leaveRepo;
	
	@Autowired
	private IDutyService dutyService;
	
	@Override
	public Admin checkAdminLogin(String username, String password) {
		return adminRepo.findByUsernameAndPassword(username, password);
	}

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
	public Manager addManager(Manager manager) {
		Long managerId = generateRandomId();
		String randomPass = generateRandomPassword(8);
		manager.setId(managerId);
		manager.setPassword(randomPass);
		Manager savedManager = managerRepo.save(manager);
		
		String subject = "Manager Account Access Details";

		String body = "Hello " + savedManager.getName() + ",\n\n"
		        + "Your manager account has been successfully created by the administrator "
		        + "in the Employee Management Portal.\n\n"
		        + "You can log in using the following credentials:\n\n"
		        + "Email: " + savedManager.getEmail() + "\n"
		        + "Password: " + savedManager.getPassword() + "\n\n"
		        + "Please use the above password provided by the administrator "
		        + "to access your account.\n\n"
		        + "If you face any issues accessing your account, please contact "
		        + "the administrator.\n\n"
		        + "Regards,\n"
		        + "Employee Management System Team";
		
		System.out.println("manager account access details email initiated...");
		emailService.sendEmail(savedManager.getEmail(), subject, body);
		return savedManager;
	}


	@Override
	public String deleteEmployee(Long id) {
		Employee emp = employeeRepo.findById(id).orElseThrow(() ->
										new EmployeeNotFoundException(
												"Employee Not Found With Id " + id));
		employeeRepo.delete(emp);
		return "Employee deleted successfully..";
		
	}


	@Override
	public String deleteManager(Long id) {
		Manager manager = managerRepo.findById(id).orElseThrow(()->
		 								new ManagerNotFoundException(
		 										"Manager Not Found With Id "+id));
		managerRepo.delete(manager);
		return "Manager deleted successfully..";
		
	}


	@Override
	public List<Employee> viewAllEmployees() {
		return employeeRepo.findAll();
	}


	@Override
	public List<Manager> viewAllManagers() {
		return managerRepo.findAll();
	}


	@Override
	public long getManagerCount() {
		return managerRepo.count();
	}


	@Override
	public long getEmployeeCount() {
		return employeeRepo.count();
	}


	@Override
	public Duty assignDutyToManager(Duty duty, Long managerId, Integer adminId) {
		return dutyService.assignDutyToManagerByAdmin(managerId, adminId, duty);
	}


	@Override
	public Duty assignDutyToEmployee(Duty duty, Long employeeId, Integer adminId) {
		return dutyService.assignDutyToEmployeeByAdmin(employeeId, adminId, duty);
	}


	@Override
	public List<Leave> viewAllLeaveApplications() {
		return leaveRepo.findAll();
	}

	@Override
	public Admin getAdminByUsername(String username) {
		Admin admin = adminRepo.findByUsername(username);
		if(admin == null) {
			throw new AdminNotFoundException("Admin Not Found");
		}
		return admin;
	}

	@Override
	public Employee updateEmployeeAccountStatus(Long eid, String status) {
		Employee emp = employeeRepo.findById(eid).orElseThrow(() ->
							new EmployeeNotFoundException(
									"Employee Not Found With Id " + eid));
		if (!status.equalsIgnoreCase("ACTIVE")
		         && !status.equalsIgnoreCase("INACTIVE")
		         && !status.equalsIgnoreCase("BLOCKED")) {
		    return null;
		}
		emp.setAccountStatus(status);
		Employee savedEmployee = employeeRepo.save(emp);
		return savedEmployee;
	}

	@Override
	public Admin adminRegister(Admin admin) {
		return adminRepo.save(admin);
	}
	
}
