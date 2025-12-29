package com.javaintro;

class Person {
	String name;

	Person(String name) {
		System.out.println("****** ONE ARG CONSTRUCTOR FROM PERSON******");
		this.name = name;

	}

	public static void main() {
		System.out.println("*******************************");
	}
}

public class Employee2 extends Person {
	int empId;
	double sal;

	Employee2(int empId, double sal, String name) {

		super(name);
		this.empId = empId;
		this.sal = sal;
		System.out.println("PARAMETERISED CONSTRUCTOR FROM EMPLOYEE:");
		show();
	}

	public static void main(String[] args) {
		Employee2 e = new Employee2(1, 250000, "JAGRUTH");
	}

	void show() {
		System.out.println("PERSON NAME: " + name);
		System.out.println("Employee Id: " + empId);
		System.out.println("Employee Salary: " + sal);
	}
}
