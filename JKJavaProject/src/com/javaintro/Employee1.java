package com.javaintro;

public class Employee1 {
	byte empid = 60;
	String empname = "JAGRUTH";
	double salary = 49540.00f;

	 {

//		 Employee1 S= new Employee1();
		
//		salary = salary + (double) (salary * (0.1));
		double d=salary+(salary*(0.1));
		System.out.println("Employee id= " + empid);
		System.out.println("Employee Name= " + empname);
		System.out.println("Employee Salary= "+d);
//		System.out.println("Employee Salary= " + salary);
	}

	public static void main(String[] args) {
		System.out.println("******Details of the Employee******");
	new Employee1();
	
	}
}