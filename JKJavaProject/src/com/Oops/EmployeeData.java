package com.Oops;

public class EmployeeData {

	public static void main(String[] args) {
		EmployeeEncaps e=new EmployeeEncaps();
		e.setEid(101);
		e.setEname("JAGRUTH");
		e.setsal(200000);
		System.out.println(e.getEid());
		System.out.println(e.getEname());
		System.out.println(e.getsal());
	}
}
