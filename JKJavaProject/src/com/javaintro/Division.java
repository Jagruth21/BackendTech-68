package com.javaintro;

import java.util.Scanner;

public class Division {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		System.out.println("a= " + a);
		System.out.println("b= " + b);
		float c = a / b;
		System.out.println("Quotient= " + c);
		int d = a % b;
		System.out.println("Remainder= " + d);
	}

}
