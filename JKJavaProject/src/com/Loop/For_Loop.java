package com.Loop;

import java.util.Scanner;

public class For_Loop {

	public static void main(String[] args) {
		int b, res = 0;
		int count = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER THE DIGIT NUMBER:");
		int a = sc.nextInt();
		System.out.println("ENTER A NUMBER TO FIND DUPLIACTES:");
		int digit = sc.nextInt();
		for (int i = 0; a > 0; i++) {
			b = a % 10;
			a = a / 10;
			res = res + b;
			if (b == digit) {
				count++;
			}
		}
		System.out.println("SUM OF GIVEN NUMBER: " + res);
		System.out.println("DUPLICATES OF GIVEN DIGIT:" + count);
		sc.close();

	}
}
