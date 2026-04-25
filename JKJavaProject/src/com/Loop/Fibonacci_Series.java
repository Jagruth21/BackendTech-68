package com.Loop;

import java.util.Scanner;

public class Fibonacci_Series {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number: ");
		long a= sc.nextLong();
		long b = 0; 
		long c= 1;
		System.out.print(b + " " + c);
		for (int i = 1; i <= a; i++) {
			long d = b + c;
			System.out.print(" " + d);
			b=c;
			c=d;
		}
		sc.close();
	}
}
