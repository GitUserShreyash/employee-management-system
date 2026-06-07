package com.shreyash.demo.service;

import java.util.List;

import com.shreyash.demo.model.Leave;

public interface ILeaveService {
	public Leave applyLeaveByEmployee(Leave leave, Long empid);
	public List<Leave> viewLeavesByEmployee(Long empid);
	public List<Leave> viewAllPendingLeaves();
	public Leave applyLeavesByManager(Leave leave, Long managerId);
	public List<Leave> viewLeavesByManager(Long managerId);
	public Leave updateLeaveStatus(Long leaveId, String status);
	
}
