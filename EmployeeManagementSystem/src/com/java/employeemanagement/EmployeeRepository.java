package com.java.employeemanagement;

import java.util.ArrayList;

public class EmployeeRepository {

	ArrayList<Employee> employees = new ArrayList<>();

	public String addNewEmployee(Employee emp) {
		employees.add(emp);
		return "Employee added!";
	}

	public ArrayList<Employee> viewAllEmployee() {
		return employees;
	}

	public Employee searchEmpById(int id) {
		if (!(employees.isEmpty())) {
			for (Employee employee : employees) {
				if (employee.id == id)
					return employee;
			}
		}

		return null;
	}

	public String updateEmployee(int id, String name, String dept) {
		for (Employee employee : employees) {
			if (employee.id == id) {
				employee.name = name;
				employee.dept = dept;

				return "Employee updated!";
			}
		}

		return "Employee not found!! --> Repo";
	}

	public String deleteEmployee(int id) {
		for (Employee employee : employees) {
			if (employee.id == id) {
				System.out.println(employees.remove(employee) ? "In progress..." : "Failed");
				return (searchEmpById(id) != null ? "Deletion failed" : "Deleted successfully");
			}
		}
		return "Deletion failed";
	}

}
