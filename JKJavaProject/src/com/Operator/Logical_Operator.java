package com.Operator;

import java.util.Scanner;

public class Logical_Operator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER ATTENDANCE PERCENTAGE: ");
		int a = sc.nextInt();
		System.out.println("YOUR ATTENDANCE PERCENTAGE:" + a);
		System.out.println("ENTER EXAM SCORE: ");
		int b = sc.nextInt();
		System.out.println("YOUR SCORE IN EXAMS:" + b);
		if (a >= 75 && b >= 60)
			System.out.println("YOU ARE ELIGIBLE FOR SCHOLARSHIP");
		else
			System.out.println("YOU ARE NOT ELIGIBLE FOR SCHOLARSHIP");

		sc.close();
	}

}
