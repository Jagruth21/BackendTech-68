package com.Loop;

import java.util.Scanner;

public class ExampleWhile {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int num = sc.nextInt();
		int temp = num;
		int digit = 0;
		int Firstlarge = 0;
		int Secondlarge = 0;
		while (num > 0) {
			digit = num % 10;
			if (digit > Firstlarge) {
				Firstlarge = digit;
			}
			num = num / 10;
		}
		System.out.println("THE FIRST_LARGEST NUMBER IS:" + Firstlarge);
		while (temp > 0) {
			digit = temp % 10;
			if (digit < Firstlarge && digit > Secondlarge) {
				Secondlarge = digit;
			}
			temp = temp / 10;
		}
		System.out.println("THE SECOND_LARGE NUMBER IS: " + Secondlarge);
		sc.close();
	}
}
