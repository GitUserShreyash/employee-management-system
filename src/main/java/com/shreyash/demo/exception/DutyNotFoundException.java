package com.shreyash.demo.exception;


public class DutyNotFoundException extends RuntimeException{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public DutyNotFoundException(String message) {
        super(message);
    }
}
