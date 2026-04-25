package com.Loop;

import java.util.Scanner;

public class Factorial_Example {
	// Using Recursion Method, To Print Factorial Numbers
	static long Find_Fact(long n) {
		if (n <= 1) {
			return 1;
		}
		return n * Find_Fact(n - 1);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		long n = sc.nextLong();
//		long fact=1;		//Factorial method 
//		for(long i=n;i>0;i--) {
//			fact=fact*i;
//		}
		long fact = Find_Fact(n);
		System.out.println("Factorial of a Number: " + fact);
		sc.close();
	}
}
