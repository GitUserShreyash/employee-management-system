package com.shreyash.demo.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "employee_table")
@Getter
@Setter
@ToString
public class Employee {
	@Id
	@Column(name="emp_id")
	private Long id;
	
	@Column(name="emp_username",nullable = false,unique = true)
	private String username;
	
	@Column(name="emp_pass",nullable = false)
	private String password;
	
	@Column(name="emp_email",nullable = false,unique = true)
	private String email;
	
	@Column(name="emp_name",nullable = false)
	private String name;
	
	@Column(name="emp_gender",nullable = false)
	private String gender;
	
	@Column(name="emp_age",nullable = false)
	private int age;
	
	@Column(name="emp_designation",nullable = false)
	private String designation;
	
	@Column(name="emp_dept",nullable = false)
	private String department;
	
	@Column(name="emp_sal",nullable = false)
	private double sal;
	
	@Column(name="emp_contact",nullable = false,unique = true)
	private String contact;
	
	@ManyToOne
	@JoinColumn(name = "manager_id")
	private Manager manager;
	
	@OneToMany(mappedBy = "employee",cascade = CascadeType.ALL)
	private List<Leave> leaves;
	
	@OneToMany(mappedBy = "employee",cascade = CascadeType.ALL)
	private List<Duty> duty;
	
	@Column(name="emp_accstatus",nullable = false)
	private String accountStatus;
	
}
