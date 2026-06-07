package com.shreyash.demo.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeDTO {

    private Long id;

    private String username;

    private String email;

    private String name;

    private String gender;

    private int age;

    private String designation;

    private String department;

    private double sal;

    private String contact;

    private String accountStatus;

    private Long managerId;

    private String managerName;
}