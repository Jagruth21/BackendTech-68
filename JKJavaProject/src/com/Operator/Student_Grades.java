package com.Operator;

import java.util.Scanner;

public class Student_Grades {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student Marks: ");
		int marks = sc.nextInt();
		String Obtained_marks = (marks >= 90 && marks <= 100) ? "A"
				: (marks >= 80 && marks <= 89) ? "B"
						: (marks >= 70 && marks <= 79) ? "C"
								: (marks >= 50 && marks <= 69) ? "D"
										: (marks >= 35 && marks <= 49) ? "E"
												: (marks >= 0 && marks <= 34) ? "F"
														: (marks > 100 || marks < 0) ? "INVALID" : "NOT EXIST";
		
		System.out.println("OBTAINED MARKS BY STUDENT: " + Obtained_marks);
		sc.close();
	}

}
