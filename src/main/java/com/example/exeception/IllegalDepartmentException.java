package com.example.exeception;

public class IllegalDepartmentException extends RuntimeException {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public IllegalDepartmentException(String message) {
			super(message);
	}

}
