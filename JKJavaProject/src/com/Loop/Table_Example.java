package com.Loop;

import java.util.Scanner;

public class Table_Example {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number: ");
		long n = sc.nextLong();
		System.out.println("Enter a Number till where to print: ");
		long num = sc.nextLong();
		for (long i = 1; i <= num; i++) {
			System.out.println(n + "x" + i + "=" + (n * i));
		}
		sc.close();
	}
}
