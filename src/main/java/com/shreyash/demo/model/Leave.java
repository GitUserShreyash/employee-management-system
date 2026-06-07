package com.shreyash.demo.model;

import java.time.LocalDate;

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
@Table(name = "leave_table")
@ToString
public class Leave {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="leave_sdate",nullable = false)
	private LocalDate startDate;
	
	@Column(name="leave_edate",nullable = false)
	private LocalDate endDate;
	
	@Column(name="leave_reason",nullable = false)
	private String reason;
	
	@Column(name="leave_status",nullable = false)
	private String status;
	
	@ManyToOne
	@JoinColumn(name="emp_id")
	private Employee employee;
	
	@ManyToOne
	@JoinColumn(name="manager_id")
	private Manager manager;
}
