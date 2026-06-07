package com.shreyash.demo.dto;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LeaveDTO {

    private Long id;

    private LocalDate startDate;

    private LocalDate endDate;

    private String reason;

    private String status;

    private Long employeeId;

    private String employeeName;

    private Long managerId;

    private String managerName;
}