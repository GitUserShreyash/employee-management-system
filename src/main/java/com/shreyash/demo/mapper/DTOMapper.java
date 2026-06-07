package com.shreyash.demo.mapper;

import org.springframework.stereotype.Component;

import com.shreyash.demo.dto.AdminDTO;
import com.shreyash.demo.dto.DutyDTO;
import com.shreyash.demo.dto.EmployeeDTO;
import com.shreyash.demo.dto.LeaveDTO;
import com.shreyash.demo.dto.ManagerDTO;
import com.shreyash.demo.model.Admin;
import com.shreyash.demo.model.Duty;
import com.shreyash.demo.model.Employee;
import com.shreyash.demo.model.Leave;
import com.shreyash.demo.model.Manager;

@Component
public class DTOMapper {
	
	public EmployeeDTO mapToDTO(Employee emp) {

	    EmployeeDTO dto = new EmployeeDTO();

	    dto.setId(emp.getId());
	    dto.setUsername(emp.getUsername());
	    dto.setEmail(emp.getEmail());
	    dto.setName(emp.getName());
	    dto.setGender(emp.getGender());
	    dto.setAge(emp.getAge());
	    dto.setDesignation(emp.getDesignation());
	    dto.setDepartment(emp.getDepartment());
	    dto.setSal(emp.getSal());
	    dto.setContact(emp.getContact());
	    dto.setAccountStatus(emp.getAccountStatus());

	    if (emp.getManager() != null) {
	        dto.setManagerId(emp.getManager().getId());
	        dto.setManagerName(emp.getManager().getName());
	    }

	    return dto;
	}
	
	public ManagerDTO mapToDTO(Manager manager) {

	    ManagerDTO dto = new ManagerDTO();

	    dto.setId(manager.getId());
	    dto.setName(manager.getName());
	    dto.setEmail(manager.getEmail());
	    dto.setUsername(manager.getUsername());
	    dto.setDepartment(manager.getDepartment());
	    dto.setContact(manager.getContact());

	    dto.setEmployeeCount(
	        manager.getEmployees() == null
	        ? 0
	        : manager.getEmployees().size()
	    );

	    return dto;
	}
	
	public AdminDTO mapToDTO(Admin admin) {
		AdminDTO dto = new AdminDTO();
		
		dto.setId(admin.getId());
		dto.setEmail(admin.getEmail());
		dto.setUsername(admin.getUsername());
		
		return dto;	
	}
	
	public DutyDTO mapToDTO(Duty duty) {

        DutyDTO dto = new DutyDTO();

        dto.setId(duty.getId());

        dto.setTitle(duty.getTitle());

        dto.setDescription(duty.getDescription());

        // assigned to employee
        if (duty.getEmployee() != null) {

            dto.setEmployeeId(
                    duty.getEmployee().getId());

            dto.setEmployeeName(
                    duty.getEmployee().getName());
        }

        // assigned to manager
        if (duty.getManager() != null) {

            dto.setManagerId(
                    duty.getManager().getId());

            dto.setManagerName(
                    duty.getManager().getName());
        }

        // assigned by manager
        if (duty.getAssignedByManager() != null) {

            dto.setAssignedByManagerId(
                    duty.getAssignedByManager().getId());

            dto.setAssignedByManagerName(
                    duty.getAssignedByManager().getName());
        }

        // assigned by admin
        if (duty.getAssignedByAdmin() != null) {

            dto.setAssignedByAdminId(
                    duty.getAssignedByAdmin().getId());

            dto.setAssignedByAdminUsername(
                    duty.getAssignedByAdmin().getUsername());
        }

        return dto;
    }
	
	public LeaveDTO mapToDTO(Leave leave) {

        LeaveDTO dto = new LeaveDTO();

        dto.setId(leave.getId());
        dto.setStartDate(leave.getStartDate());
        dto.setEndDate(leave.getEndDate());
        dto.setReason(leave.getReason());
        dto.setStatus(leave.getStatus());

        if (leave.getEmployee() != null) {
            dto.setEmployeeId(
                    leave.getEmployee().getId());

            dto.setEmployeeName(
                    leave.getEmployee().getName());
        }

        if (leave.getManager() != null) {
            dto.setManagerId(
                    leave.getManager().getId());

            dto.setManagerName(
                    leave.getManager().getName());
        }

        return dto;
    }
}
