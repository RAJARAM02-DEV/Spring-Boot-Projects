package com.java.employeemanagement;

import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeController {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		EmployeeService empService = new EmployeeService();
		while (true) {
			System.out.println(
					"1. Add new employee\n2. View all employees \n3. search by ID\n4. Update employee detail\n5. Delete employee detail\n6. Exit");
			int input = scanner.nextInt();
			switch (input) {
			case 1: {
				System.out.print("Enter employee details:\nID:");
				int id = scanner.nextInt();
				System.out.print("Name:");
				String name = scanner.next();
				System.out.print("Department:");
				String dept = scanner.next();
				System.out.println(empService.createEmpObject(id, name, dept));
			}
				break;

			case 2: {
				ArrayList<Employee> response = empService.viewAllEmployee();
				if(!(response.isEmpty())) {
					System.out.println(response);
				}else {
					System.out.println("No object to print!!");
				}
			}
				break;

			case 3: {
				System.out.println("Enter employee id: ");
				int id = scanner.nextInt();
				if (empService.searchEmpById(id) != null)
					System.out.println(empService.searchEmpById(id));
				else
					System.out.println("No employee found with the given ID: " + id);
			}
				break;

			case 4: {
				System.out.println("Enter the employee id: ");
				int id = scanner.nextInt();
				if (empService.searchEmpById(id) != null) {
					System.out.println("Employee found! Please update the following..");
					System.out.print("Enter name:");
					String name = scanner.next();
					System.out.print("Enter dept:");
					String dept = scanner.next();

					System.out.println(empService.updateEmployee(id, name, dept));
				} else
					System.out.println("No employee found with the given ID: " + id);
			}
				break;

			case 5: {
				System.out.print("Enter employee ID: ");
				int id = scanner.nextInt();
				if (empService.searchEmpById(id) != null) {
					System.out.println("Employee found! Are you sure you want to delete this employee? Yes/No");
					String response = scanner.next();
					if (response.equals("Yes")) {
						System.out.println(empService.deleteEmployee(id));
					} else {
						System.out.println("Deletion terminated!!");
					}
				} else {
					System.out.println("No employee found with the given ID: " + id);
				}
			}
				break;

			case 6: {
				scanner.close();
				System.exit(0);
			}
			}
		}

	}
}
