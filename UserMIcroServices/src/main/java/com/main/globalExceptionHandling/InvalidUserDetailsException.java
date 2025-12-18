package com.main.globalExceptionHandling;


public class InvalidUserDetailsException extends RuntimeException {
		
	private static final long serialVersionUID = 1L;

	public InvalidUserDetailsException(String message) {
		super(message);
	}
	
	public InvalidUserDetailsException() {
		super();
	}
}
