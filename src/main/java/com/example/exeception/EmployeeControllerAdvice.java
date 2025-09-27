package com.example.exeception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.model.APIErrorResponse;

@RestControllerAdvice
public class EmployeeControllerAdvice {
	
//	Employee Not Found Exception
	
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<APIErrorResponse> handleNotFound(EmployeeNotFoundException ex){
		
		APIErrorResponse apiErrorResponse = new APIErrorResponse();
		
		apiErrorResponse.setStatus(HttpStatus.NOT_FOUND.value());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		apiErrorResponse.setMessage(ex.getMessage());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
								      	     .header("error info", "the employee Not Found")
								      	     .body(apiErrorResponse);
	}
	
	
//	 Illegal Department Exception
	@ExceptionHandler(IllegalDepartmentException.class)
	public ResponseEntity<APIErrorResponse> handleExtraDepartment(IllegalDepartmentException departmentException)
	{
		
		APIErrorResponse apiErrorResponse = new APIErrorResponse();
		
		apiErrorResponse.setStatus(HttpStatus.BAD_REQUEST.value());
		apiErrorResponse.setMessage(departmentException.getMessage());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								   			  .header("error info",  "Department is Not Allowed")
								   			  .body(apiErrorResponse);
	}
	
	
//		Invalid Gender Exception
	@ExceptionHandler(InvalidGenderException.class)
	public ResponseEntity<APIErrorResponse> handleGender(InvalidGenderException exception)
	{
		APIErrorResponse apiErrorResponse = new APIErrorResponse();
		
		apiErrorResponse.setStatus(HttpStatus.BAD_REQUEST.value());
		apiErrorResponse.setMessage(exception.getMessage());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								   			  .header("error info",  "Gender is Not Allowed")
								   			  .body(apiErrorResponse);
	}
	
	
//	 Fields Are Not Valid Exception
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleAllFields(MethodArgumentNotValidException exception)
	{
		Map<String, String> errorMessages = new HashMap<>();
		
//		Collect field Errors 
		exception.getBindingResult()
				        .getAllErrors()
				        .forEach(error -> {
				        	String fieldName = ((FieldError) error).getField();
				        	String message = error.getDefaultMessage();
				        	errorMessages.put(fieldName, message);
				        	
				        });
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								   			  .header("error info",  "Enter All the Fields")
								   			  .body(errorMessages);
		
	}
}
