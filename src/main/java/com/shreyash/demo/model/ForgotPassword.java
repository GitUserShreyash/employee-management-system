package com.shreyash.demo.model;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


@Getter
@Setter
@ToString
public class ForgotPassword {

	@Column(nullable = false)
	private String email;
	
	@Column(nullable = false)
	private String newPass;
	
}
