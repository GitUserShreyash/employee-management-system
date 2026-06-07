package com.shreyash.demo.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@Table(name = "manager_table")
@ToString
public class Manager {

	@Id
	@Column(name = "manager_id")
	private Long id;
	
	@Column(name="manager_name",nullable = false)
	private String name;
	
	@Column(name="manager_email",nullable = false,unique = true)
	private String email;
	
	@Column(name="manager_username",nullable = false,unique = true)
	private String username;
	
	@Column(name="manager_password",nullable = false)
	private String password;
	
	@Column(name="manager_dept",nullable = false)
	private String department;
	
	@Column(name="manager_contact",nullable = false,unique = true)
	private String contact;
	
	@OneToMany(mappedBy = "manager",cascade = CascadeType.ALL)
	private List<Employee> employees;
	
	@OneToMany(mappedBy = "assignedByManager",cascade = CascadeType.ALL)
	private List<Duty> dutiesAssigned;
	
	@OneToMany(mappedBy = "manager",cascade = CascadeType.ALL)
	private List<Leave> leaves;
	
	@OneToMany(mappedBy = "manager",cascade = CascadeType.ALL)
	private List<Duty> duty;
}
