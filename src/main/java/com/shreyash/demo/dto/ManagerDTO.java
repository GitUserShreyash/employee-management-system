package com.shreyash.demo.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ManagerDTO {

    private Long id;

    private String name;

    private String email;

    private String username;

    private String department;

    private String contact;

    private int employeeCount;
}