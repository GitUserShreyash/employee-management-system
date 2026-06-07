package com.shreyash.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shreyash.demo.dto.AdminDTO;
import com.shreyash.demo.dto.DutyDTO;
import com.shreyash.demo.dto.EmployeeDTO;
import com.shreyash.demo.dto.LeaveDTO;
import com.shreyash.demo.dto.LoginRequest;
import com.shreyash.demo.dto.LoginResponse;
import com.shreyash.demo.dto.ManagerDTO;
import com.shreyash.demo.mapper.DTOMapper;
import com.shreyash.demo.model.Admin;
import com.shreyash.demo.model.Duty;
import com.shreyash.demo.model.Employee;
import com.shreyash.demo.model.Manager;
import com.shreyash.demo.security.JWTUtilizer;
import com.shreyash.demo.service.IAdminService;

@RestController
@RequestMapping("/admin")
public class AdminController {

	@Autowired
	private IAdminService adminService;
	
	@Autowired
	private JWTUtilizer jwtUtilizer;
	
	@Autowired
	private DTOMapper mapper;
	
	@PostMapping("/admin/register")
	public ResponseEntity<AdminDTO> registerAdmin(@RequestBody Admin dto){
	    Admin admin = adminService.adminRegister(dto);
	    return ResponseEntity.status(HttpStatus.CREATED).body(mapper.mapToDTO(admin));
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequest req){
		Admin admin = adminService.checkAdminLogin(req.getUsername(), req.getPassword());
		if(admin!=null) {
			String token = jwtUtilizer.generateJWTToken(admin.getUsername(), "ADMIN");
			return ResponseEntity.ok(new LoginResponse(token,"ADMIN"));
		}
		return ResponseEntity.status(401)
		        .body("Invalid Credentials");
	}
	
	@PostMapping("/managers")
	public ResponseEntity<ManagerDTO> addManager(@RequestBody Manager manager){
		Manager savedManager = adminService.addManager(manager);
		return ResponseEntity.status(HttpStatus.CREATED).body(mapper.mapToDTO(savedManager));
	}
	
	@GetMapping("/managers")
	public ResponseEntity<List<ManagerDTO>> viewAllManagers(){
		
		List<ManagerDTO> managers = new ArrayList<>();
		adminService.viewAllManagers().forEach(mang->{
			managers.add(mapper.mapToDTO(mang));
		});
		
		return ResponseEntity.ok(managers);
	}
	
	@GetMapping("/employees")
	public ResponseEntity<List<EmployeeDTO>> viewAllEmployees(){
		
		List<EmployeeDTO> employees = new ArrayList<>();
		adminService.viewAllEmployees().forEach(emp->{
			employees.add(mapper.mapToDTO(emp));
		});
		
		return ResponseEntity.ok(employees);
	} 
	
	@PostMapping("/managers/{managerId}/duties")
	public ResponseEntity<DutyDTO> assignDutyToManager(@PathVariable Long managerId, @RequestBody Duty duty){
		String username = SecurityContextHolder.getContext().getAuthentication().getName();

		Admin admin = adminService.getAdminByUsername(username);
		
		if (admin == null) {
	        return ResponseEntity
	                .status(HttpStatus.UNAUTHORIZED)
	                .build();
	    }
		
		Duty savedDuty = adminService.assignDutyToManager(duty, managerId, admin.getId());
		
		if (savedDuty == null) {
	        return ResponseEntity
	                .status(HttpStatus.NOT_FOUND)
	                .build();
	    }
		
		return ResponseEntity.status(HttpStatus.CREATED).body(mapper.mapToDTO(savedDuty));
	}
	
	@PostMapping("/employees/{employeeId}/duties")
	public ResponseEntity<DutyDTO> assignDutyToEmployee(@PathVariable Long employeeId, @RequestBody Duty duty){
		String username = SecurityContextHolder.getContext().getAuthentication().getName();

		Admin admin = adminService.getAdminByUsername(username);
		
		if (admin == null) {
	        return ResponseEntity
	                .status(HttpStatus.UNAUTHORIZED)
	                .build();
	    }
		
		Duty savedDuty = adminService.assignDutyToEmployee(duty, employeeId, admin.getId());
		
		if (savedDuty == null) {
	        return ResponseEntity
	                .status(HttpStatus.NOT_FOUND)
	                .build();
	    }
		
		return ResponseEntity.status(HttpStatus.CREATED).body(mapper.mapToDTO(savedDuty));
	}
	
	
	@PutMapping("/employees/{employeeId}/account-status")
	public ResponseEntity<EmployeeDTO> updateEmployeeAccountStatus(@PathVariable Long employeeId, @RequestParam String status){
		Employee emp =adminService.updateEmployeeAccountStatus(employeeId, status);
		if(emp == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		
		return ResponseEntity.ok(mapper.mapToDTO(emp));
	}
	
	@DeleteMapping("/employees/{employeeId}")
	public ResponseEntity<String> deleteEmployee(@PathVariable Long employeeId){
		String msg = adminService.deleteEmployee(employeeId);
		if(msg==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee not found");
		}
		return ResponseEntity.ok(msg);
	}
	
	@DeleteMapping("/managers/{managerId}")
	public ResponseEntity<String> deleteManager(@PathVariable Long managerId){
		String msg = adminService.deleteManager(managerId);
		if(msg==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Manager not found");
		}
		return ResponseEntity.ok(msg);
	}
	
	@GetMapping("/managers/count")
	public ResponseEntity<Long> getManagerCount(){
		return ResponseEntity.ok(adminService.getManagerCount());
	}
	
	@GetMapping("/employees/count")
	public ResponseEntity<Long> getEmployeeCount(){
		return ResponseEntity.ok(adminService.getEmployeeCount());
	}
	
	@GetMapping("/leaves")
	public ResponseEntity<List<LeaveDTO>> viewAllLeaveApplications(){
		List<LeaveDTO> leaves = new ArrayList<>();
		adminService.viewAllLeaveApplications().forEach(leave->{
			leaves.add(mapper.mapToDTO(leave));
		});
		
		return ResponseEntity.ok(leaves);
	}
}
