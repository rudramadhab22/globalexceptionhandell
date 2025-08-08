package com.ex.exception;

@SuppressWarnings("serial")
public class StudentNotFound extends RuntimeException{

	public StudentNotFound(String string) {
		super(string);
	}

}
