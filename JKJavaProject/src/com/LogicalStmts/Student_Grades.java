package com.LogicalStmts;

import java.util.Scanner;

public class Student_Grades {			// FINDING GRADES BY USING SWITCH CASES

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student Marks: ");
		int marks = sc.nextInt();
		switch (marks / 10) {
		case 10, 9 -> System.out.println("OBTAINED MARKS BY STUDENT: " + (marks) + " AND GRADE IS: A+");
		case 8 -> System.out.println("OBTAINED MARKS BY STUDENT: " + (marks) + " AND GRADE IS: A");
		case 7 -> System.out.println("OBTAINED MARKS BY STUDENT: " + (marks) + " AND GRADE IS: B");
		case 6, 5 -> System.out.println("OBTAINED MARKS BY STUDENT: " + (marks) + " AND GRADE IS: C");
		case 4 -> System.out.println("OBTAINED MARKS BY STUDENT: " + (marks) + " AND GRADE IS: D");
		case 3, 2, 1, 0 -> System.out.println("OBTAINED MARKS BY STUDENT: " + (marks) + " AND GRADE IS: F");
		}
		sc.close();
	}
}
