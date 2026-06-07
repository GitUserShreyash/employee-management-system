package com.shreyash.demo.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DutyDTO {

    private Long id;

    private String title;

    private String description;

    // duty assigned to employee
    private Long employeeId;
    private String employeeName;

    // duty assigned to manager
    private Long managerId;
    private String managerName;

    // assigned by manager
    private Long assignedByManagerId;
    private String assignedByManagerName;

    // assigned by admin
    private Integer assignedByAdminId;
    private String assignedByAdminUsername;
}