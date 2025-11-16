package com.ecom.exceptions;

public class ApiGenericException extends RuntimeException
{
	private static final long serialVersionUID = 1L;
	
	public ApiGenericException(String message)
	{
		super(message);
	}
  
}
