package com.constructors;

public class Employee {
	static String Company_Name="TECHSOFT PVT LTD";
	int empid;
	String ename;
	double salary;

	Employee(int empid,String ename,double salary ) {
		this.empid=empid;
		this.ename=ename;
		this.salary=salary;
	}
	Employee(Employee e,double salary){
		this.empid=e.empid;
		this.ename=e.ename;
		this.salary=salary;
	}

	public static void main(String[] args) {
		Employee e=new Employee(1,"JAGRUTH",750000);	
		Employee e1=new Employee(e,955497);
		e.display();
		System.out.println("****************************************");
		e1.display();
	}

	void display() {
		System.out.println("Enter Company_Name: "+Company_Name);
		System.out.println("Enter Employee_Id: "+empid);
		System.out.println("Enter Employee_Name: "+ename);
		System.out.println("Enter Employee_Salary: "+salary);
	}
}
