package com.Operator;

import java.util.Scanner;

public class Ternary_Operator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter MARKS:");
//		int a = sc.nextInt();
//		String marks = (a >= 40) ? "PASS": "FAIL";
//		System.out.println("YOU PASSED THE EXAM: "+marks);
		
		int b=20;
		int c=30;
		int d=(b>c)?b++:c++;
		System.out.println(d);
		sc.close();
	}

}
