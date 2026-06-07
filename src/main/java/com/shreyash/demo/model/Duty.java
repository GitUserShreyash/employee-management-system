package com.shreyash.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@Table(name = "duty_table")
@ToString
public class Duty {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="duty_title",nullable = false)
	private String title;
	
	@Column(name="duty_descr",nullable = false)
	private String description;
	
	@ManyToOne
	@JoinColumn(name="emp_id")
	private Employee employee;
	
	@ManyToOne
	@JoinColumn(name="manager_id")
	private Manager manager;
	
	@ManyToOne
	@JoinColumn(name = "assignedByManager")
	private Manager assignedByManager;
	
	@ManyToOne
	@JoinColumn(name = "assignedByAdmin")
	private Admin assignedByAdmin;
	
}
