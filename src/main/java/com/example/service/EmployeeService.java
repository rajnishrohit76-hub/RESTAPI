package com.example.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.exeception.EmployeeNotFoundException;
import com.example.exeception.IllegalDepartmentException;
import com.example.exeception.InvalidGenderException;
import com.example.model.Employee;
import com.example.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    public Employee saveEmployeeData(Employee employee) {

//    	 1. Normalize and validate Department (Accept only HR, Dev, Test)
		    	String department = employee.getDepartment().trim().toLowerCase();
		    	if(department.equals("hr") || department.equals("dev") || department.equals("test")) {
		    		employee.setDepartment(department.substring(0,1).toUpperCase() + department.substring(1));
		    	}
		    	else {
		    		throw new IllegalDepartmentException("Invalid Department!!! Only Hr, Dev , Test is Allowed");
		    	}
	
//   	2. Normalize and validate Gender
	        String gender = employee.getGender().trim();
	        if (gender.equalsIgnoreCase("Male")) {
	            employee.setGender("M");
	        } else if (gender.equalsIgnoreCase("Female")) {
	            employee.setGender("F");
	        } else if (!gender.equals("M") && !gender.equals("F")) {
	        	
	            throw new InvalidGenderException("Invalid gender. Only 'M' or 'F' are accepted.");
	        }
	
//	       Adding Bonus: 10% of salary if salary > 30k
	        double salary = employee.getSalary();
	        double bonus = 0;
	        double totalSalary = 0;
//	         PF = 5% of salary
	        double pf = salary * 0.05;
	        
	        if (salary > 30000) {
	            bonus = salary * 0.10;
//	        Calculate tax at 30%
	           double tax = salary * 0.30;
	            
//	        Total salary = base + bonus + pf - tax
	            totalSalary = salary + bonus - pf - tax;
	            employee.setSalary(totalSalary);
	        }
	        else {
	        		totalSalary = salary - pf;
	        		employee.setSalary(totalSalary);
	        }
	        
	        
//	        Name CAPITAL LETTER ONLY
	        String name = employee.getName().trim();
	        if(! name.isEmpty()) {
	        		employee.setName(name.toUpperCase());
	        }
	        else {
	        	throw new RuntimeException("Name Cannot Be Empty");
	        }
	        
        // Save employee to repository
        return employeeRepository.save(employee);
    }

//    Fetching all Employees
		public List<Employee> getAllEmployee() {
			List<Employee> employees = employeeRepository.findAll();
			return employees;
		}

//		Fetching Employee Using Id
		public Employee getEmployeeById(Long id) {
			Optional<Employee> optionalEmployee = employeeRepository.findById(id);
			
			return optionalEmployee.orElseThrow( () -> new EmployeeNotFoundException("With this id " + id + " Employee is Not Found"));
		}

	
//	 	Deleting Employee Using ID
		public void deleteEmployeeById(Long id) {
			if(employeeRepository.existsById(id)) {
				employeeRepository.deleteById(id);
			}
			else {
				throw new EmployeeNotFoundException("With this id " + id + " Employee is Not Found");
			}	
		}

		
//		Updating Employee Using Id
		public Employee updateEmployeeById(Long id, Employee employee) {
			
			//		Based on Id Fetching the Employee
			Optional<Employee> optionalEmp = employeeRepository.findById(id);
			Employee existingEmp = optionalEmp.orElseThrow(() -> new EmployeeNotFoundException("With this id " + id + " Employee is Not Found"));
			
			//  	Updating the Existing Employee With Updated Employee
			existingEmp.setName(employee.getName());
			existingEmp.setDepartment(employee.getDepartment());
			existingEmp.setGender(employee.getGender());
			existingEmp.setSalary(employee.getSalary());
			
			//			Saving the Updated Data
			return employeeRepository.save(existingEmp);

		}

		public Employee updateSpecificEmployeeById(Long id, Map<String, Object> updatedDetails) {
			
//			Based on Id Fetching the Employee]
			Optional<Employee> optionalEmp = employeeRepository.findById(id);
			Employee existingEmp = optionalEmp.orElseThrow( () -> new EmployeeNotFoundException("With this id " + id + " Employee is Not Found"));
			
//			Updating the Existing Employee With Updated Employee
			updatedDetails.forEach( (k, v) -> {
				switch(k) {
				case "name":
						existingEmp.setName((String)v);
						break;
				case "salary":
						existingEmp.setSalary((Double)v);
						break;
				case "gender":
						existingEmp.setGender((String)v);
						break;
				case "department":		
						existingEmp.setDepartment((String)v);
						break;
				default:
					throw new IllegalArgumentException("Key is Not Valid");
				}
			}
			);
			return employeeRepository.save(existingEmp);
		}

		public List<Employee> addBulkEmployee(List<Employee> employees) {
			return employeeRepository.saveAll(employees);
		}

		public long getAllEmployeesCount() {
				long totalEmployee = employeeRepository.count();
			return totalEmployee;
		}

		public void deleteAllEmployee() {
			employeeRepository.deleteAll();
		}




}
