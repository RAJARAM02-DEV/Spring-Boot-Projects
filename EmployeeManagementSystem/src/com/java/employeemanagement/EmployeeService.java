package com.java.employeemanagement;

import java.util.ArrayList;

public class EmployeeService {

	EmployeeRepository empRepo = new EmployeeRepository();
	
	public String createEmpObject(int id, String name, String dept) {
		Employee emp = new Employee(id,name,dept);
		return empRepo.addNewEmployee(emp);
	}
	public ArrayList<Employee> viewAllEmployee(){
		return empRepo.viewAllEmployee();
	}
	
	public Employee searchEmpById(int id) {
		if(empRepo.searchEmpById(id)!=null) {
			return empRepo.searchEmpById(id);
		}else {
			return null;
		}
	}
	
	public String updateEmployee(int id,String name, String email) {
		if(empRepo.searchEmpById(id) != null) {
			return empRepo.updateEmployee(id, name, email);
		}
		
		return "Employee not found!! --> Service";
	}
	
	public String deleteEmployee(int id) {
		if(empRepo.searchEmpById(id) != null) {
			return empRepo.deleteEmployee(id);
		}
		
		return "Deletion failed";
	}
	
}
