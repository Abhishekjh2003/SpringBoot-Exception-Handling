package com.example.SpringBootException.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice

public class GlobalExceptionHandler {
	
	
	@ExceptionHandler(ArithmeticException.class)
	public String handleArithmeticException(ArithmeticException Ex)
	{
		return "Cannot divide by Zero";
	}

}
