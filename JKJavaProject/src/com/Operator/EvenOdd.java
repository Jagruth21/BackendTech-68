package com.Operator;

import java.util.Scanner;

public class EvenOdd {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Value A: ");
		int a = sc.nextInt();
		if ((a % 2) == 0) {
			System.out.println("Given Value is EVEN: ");
		} else {
			System.out.println("Given Value is ODD: ");
		}
		
		System.out.println("Enter a Value B: ");
		int b = sc.nextInt();
		if (((b % 4) == 0 && b%100!=0)||(b%400==0)) {
			System.out.println("IT IS A LEAP YEAR: ");
		} else {
			System.out.println("IT IS NOT A LEAP YEAR: ");
		}
		sc.close();
	}

}
