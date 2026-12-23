package com.CustomExceptions;

public class IncorrectEmailFormatException extends Exception{

	public IncorrectEmailFormatException(String message) {
		super(message);
	}
}
