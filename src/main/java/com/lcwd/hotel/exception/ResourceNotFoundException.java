package com.lcwd.hotel.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;

public class ResourceNotFoundException extends RuntimeException  {
	
	public ResourceNotFoundException()
	{
		super("Resource not found");
	}
	public ResourceNotFoundException(String message)
	{
		super(message);
	}

	

}
