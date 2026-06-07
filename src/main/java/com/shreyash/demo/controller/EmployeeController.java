package com.shreyash.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shreyash.demo.dto.DutyDTO;
import com.shreyash.demo.dto.EmployeeDTO;
import com.shreyash.demo.dto.LeaveDTO;
import com.shreyash.demo.dto.LoginRequest;
import com.shreyash.demo.dto.LoginResponse;
import com.shreyash.demo.mapper.DTOMapper;
import com.shreyash.demo.model.Employee;
import com.shreyash.demo.model.Leave;
import com.shreyash.demo.security.JWTUtilizer;
import com.shreyash.demo.service.IEmployeeService;
import com.shreyash.demo.service.ILeaveService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
	
	@Autowired
	private IEmployeeService employeeService;

	@Autowired
	private JWTUtilizer jwtUtilizer;
	
	@Autowired
	private DTOMapper mapper;
	
	@Autowired
	private ILeaveService leaveService;
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequest req){
		Employee employee = employeeService.checkEmployeeLogin(req.getUsername(), req.getPassword());
		if(employee!=null) {
			String token = jwtUtilizer.generateJWTToken(employee.getUsername(), "EMPLOYEE");
			return ResponseEntity.ok(new LoginResponse(token,"EMPLOYEE"));
		}
		return ResponseEntity.status(401)
		        .body("Invalid Credentials");
	}
	
	@PostMapping("/register")
	public ResponseEntity<EmployeeDTO> registerEmployee(@RequestBody Employee emp){
		Employee registeredEmp = employeeService.registerEmployee(emp);
		
		if(registeredEmp==null) {
			return ResponseEntity.badRequest().build();
		}
		return ResponseEntity.status(HttpStatus.CREATED).body(mapper.mapToDTO(registeredEmp));
	}
	
	@GetMapping("/profile")
	public ResponseEntity<EmployeeDTO> viewProfile(){
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		Employee emp = employeeService.getEmployeeByUsername(username);
		
		return ResponseEntity.ok(mapper.mapToDTO(emp));
	}
	
	@GetMapping("/duties")
	public ResponseEntity<List<DutyDTO>> viewAssignedDuties(){
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		Employee emp = employeeService.getEmployeeByUsername(username);
		
		List<DutyDTO> duties = employeeService.assignedDuty(emp.getId()).stream().map(mapper::mapToDTO).toList();
		
		return ResponseEntity.ok(duties);
	}
	
	@PostMapping("/leaves")
	public ResponseEntity<LeaveDTO> applyLeaves(@RequestBody Leave leave){
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		Employee emp = employeeService.getEmployeeByUsername(username);
		
		Leave savedLeave = leaveService.applyLeaveByEmployee(leave, emp.getId());
		
		return ResponseEntity.status(HttpStatus.CREATED).body(mapper.mapToDTO(savedLeave));
	}
	
	@GetMapping("/leaves")
	public ResponseEntity<List<LeaveDTO>> viewEmployeeLeaves(){
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		Employee emp = employeeService.getEmployeeByUsername(username);
		
		List<LeaveDTO> leaves = leaveService.viewLeavesByEmployee(emp.getId()).stream().map(mapper::mapToDTO).toList();
		
		return ResponseEntity.ok(leaves);
		
	}
}
