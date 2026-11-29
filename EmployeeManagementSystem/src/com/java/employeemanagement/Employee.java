package com.java.employeemanagement;

public class Employee {
	int id;
	String name;
//	double salary;
//	String email;
	String dept;

	public Employee(int Eid, String Ename, String Edept) {
		id = Eid;
		name = Ename;
		dept = Edept;
	}

	@Override
	public String toString() {
		return "ID: " + id + ", Name: " + name + ", Department: " + dept;
	}

}
