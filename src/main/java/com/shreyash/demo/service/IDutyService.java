package com.shreyash.demo.service;

import java.util.List;

import com.shreyash.demo.model.Duty;

public interface IDutyService {
	public Duty assignDutyToEmployeeByAdmin(Long empid, Integer adminId, Duty duty);
	public Duty assignDutyToManagerByAdmin(Long managerId, Integer adminId, Duty duty);
	
	public Duty assignDutyToEmployeeByManager(Long empid, Long managerId, Duty duty);
	public List<Duty> viewAllDutiesOfEmployee(Long empid);
	public List<Duty> viewAllDutiesOfManager(Long managerId);
	public List<Duty> viewDutiesAssignedByManager(Long managerId);
	public List<Duty> viewDutiesAssignedByAdmin(Integer adminId);
}
