package com.shreyash.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shreyash.demo.dto.ChangePasswordDTO;
import com.shreyash.demo.dto.DutyDTO;
import com.shreyash.demo.dto.EmployeeDTO;
import com.shreyash.demo.dto.LeaveDTO;
import com.shreyash.demo.dto.LoginRequest;
import com.shreyash.demo.dto.LoginResponse;
import com.shreyash.demo.dto.ResetPasswordDTO;
import com.shreyash.demo.mapper.DTOMapper;
import com.shreyash.demo.model.Duty;
import com.shreyash.demo.model.Employee;
import com.shreyash.demo.model.Leave;
import com.shreyash.demo.model.Manager;
import com.shreyash.demo.security.JWTUtilizer;
import com.shreyash.demo.service.IDutyService;
import com.shreyash.demo.service.IEmailService;
import com.shreyash.demo.service.ILeaveService;
import com.shreyash.demo.service.IManagerService;

@RestController
@RequestMapping("/manager")
public class ManagerController {
	@Autowired
	private IManagerService managerService;
	
	@Autowired
	private JWTUtilizer jwtUtilizer;
	
	@Autowired
	private DTOMapper mapper;
	
	@Autowired
	private ILeaveService leaveService;
	
	@Autowired
	private IDutyService dutyService;
	
	@Autowired
	private IEmailService emailService;
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequest req){
		Manager manager = managerService.checkManagerLogin(req.getUsername(), req.getPassword());
		if(manager!=null) {
			String token = jwtUtilizer.generateJWTToken(manager.getUsername(), "MANAGER");
			return ResponseEntity.ok(new LoginResponse(token,"MANAGER"));
		}
		return ResponseEntity.status(401)
		        .body("Invalid Credentials");
	}
	
	@GetMapping("/employees")
	public ResponseEntity<List<EmployeeDTO>> viewAllEmployees(){
		List<EmployeeDTO> employees = new ArrayList<>();
		managerService.viewAllEmployee().forEach(emp->{
			employees.add(mapper.mapToDTO(emp));
		});
		
		return ResponseEntity.ok(employees);
	}
	
	@PutMapping("/employees/{employeeId}/account-status")
	public ResponseEntity<EmployeeDTO> updateEmployeeAccountStatus(@PathVariable Long employeeId, @RequestParam String status){
		Employee emp =managerService.updateEmployeeAccountStatus(employeeId, status);
	
		return ResponseEntity.ok(mapper.mapToDTO(emp));
	}
	
	@PostMapping("/leaves")
	public ResponseEntity<LeaveDTO> applyLeave(@RequestBody Leave leave){
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		Long managerId = managerService.findManagerByUsername(username).getId();
		Leave savedLeave = leaveService.applyLeavesByManager(leave, managerId);
		return ResponseEntity.ok(mapper.mapToDTO(savedLeave));
	}
	
	@PutMapping("/employees/leaves/{leaveId}/status")
	public ResponseEntity<LeaveDTO> updateEmployeeLeaveStatus(@PathVariable Long leaveId, @RequestParam String status){
		Leave leave = leaveService.updateLeaveStatus(leaveId, status);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(mapper.mapToDTO(leave));
	}
	
	@GetMapping("/leaves")
	public ResponseEntity<List<LeaveDTO>> viewAllManagersLeaves(){
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		Long managerId = managerService.findManagerByUsername(username).getId();
		List<LeaveDTO> leaves = new ArrayList<>();
		leaveService.viewLeavesByManager(managerId).forEach(leave->{
			leaves.add(mapper.mapToDTO(leave));
		});
		return ResponseEntity.ok(leaves);
	}
	
	@PostMapping("/employees/{employeeId}/duties")
	public ResponseEntity<DutyDTO> assignDutyToEmployee(@PathVariable Long employeeId, @RequestBody Duty duty){
		String username = SecurityContextHolder.getContext().getAuthentication().getName();

		Manager manager = managerService.findManagerByUsername(username);
		
		Duty savedDuty = managerService.assignDutyToEmployeeByManager(employeeId, manager.getId(), duty);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(mapper.mapToDTO(savedDuty));
	}
	
	@GetMapping("/duties")
	public ResponseEntity<List<DutyDTO>> viewAssignedDutiesToManager(){
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		Manager manager = managerService.findManagerByUsername(username);
		List<DutyDTO> duties = new ArrayList<>();
		dutyService.viewAllDutiesOfManager(manager.getId()).forEach(duty->{
			duties.add(mapper.mapToDTO(duty));
		});
		
		return ResponseEntity.ok(duties);
	}
	
	@PostMapping("/forgot-password")
	public ResponseEntity<String> forgotPassword(
	        @RequestParam String email) {

	    String token =
	            managerService
	                    .generateResetToken(email);

	    if (token == null) {
	        return ResponseEntity
	                .status(HttpStatus.NOT_FOUND)
	                .body("Manager not found");
	    }

	    emailService.sendResetLink(email, token);

	    return ResponseEntity.ok(
	            "Reset token link sent successfully");
	}
	
	@GetMapping("/validate-token/{token}")
	public ResponseEntity<Boolean> validateToken(@PathVariable String token){
		return ResponseEntity.ok(managerService.validateResetToken(token));
	}
	
	@PostMapping("/reset-password")
	public ResponseEntity<String> resetPassword(
	        @RequestBody ResetPasswordDTO dto) {

	    if(!managerService
	            .validateResetToken(
	                    dto.getToken())) {

	        return ResponseEntity
	                .status(HttpStatus.BAD_REQUEST)
	                .body("Invalid Token");
	    }

	    managerService.updatePassword(
	            dto.getToken(),
	            dto.getNewPassword());

	    return ResponseEntity.ok(
	            "Password Updated");
	}
	
	@PutMapping("/change-password")
	public ResponseEntity<String> changePassword(@RequestBody ChangePasswordDTO dto){
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		Manager manager = managerService.findManagerByUsername(username);
		Boolean updatedManager = managerService.changePassword(manager, dto.getOldPassword(), dto.getNewPassword());
		
		if(!updatedManager) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Old password is incorrect");
		}
		
		return ResponseEntity.ok("Password changed successfully");
	}
	
	@GetMapping("/assigned-duties")
	public ResponseEntity<List<DutyDTO>> showAllAssignedDutiesByManager(){
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		Manager manager = managerService.findManagerByUsername(username);
		List<DutyDTO> duties = new ArrayList<>();
		dutyService.viewDutiesAssignedByManager(manager.getId()).forEach(duty->{
			duties.add(mapper.mapToDTO(duty));
		});
		
		return ResponseEntity.ok(duties);
	}
}
