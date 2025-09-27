package com.example.model;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
private long id;
	
	@NotBlank(message = "Name is mandatory")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
private String name;
	
	@NotBlank(message = "Department is mandatory")
    @Size(min = 2, max = 50, message = "Department must be between 2 and 50 characters")
private String department;
	
	@Min(value = 1, message = "Salary must be Greater than 0")
private double salary;
	
	@NotBlank(message = "Gender is mandatory")
    @Pattern(regexp = "Male|Female", message = "Gender must be Male, Female")
private String gender;

}
