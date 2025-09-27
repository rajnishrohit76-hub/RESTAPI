package com.example.exeception;

public class InvalidGenderException extends RuntimeException {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InvalidGenderException(String message) {
		super(message);
	}

}
