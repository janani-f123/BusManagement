package com.wipro.bus.util;

public class InvalidInputException extends Exception {
	private static final long serialVersionUID = 1L;
	private String message;

	public InvalidInputException(String message) {
		super(message);
	}
	@Override
	public String toString() {
		return "InavlidInputException: "+message;
	}
	
}
