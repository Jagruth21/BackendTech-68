package com.Loop;

import java.util.Scanner;

//A Simple Numbered While Loop and Palindrome Program:

public class While_Lp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a 3 or above digit Numbers: ");
		int n = sc.nextInt();
		int temp = n;
		int r = 0;
		int reverse = 0;
//		int sum=0;
//		int sum=1;
		while (n != 0) {
			r = n % 10;
			n = n / 10;
//			sum=sum+r;		//To Adding numbers
//			sum=sum*r;		//To Multiply numbers
			reverse = reverse * 10 + r; // To Reverse Numbers
		}
//		System.out.println("SUM IS: "+sum);
		System.out.println("REVERSE OF PLAINDROME NUMBER IS: " + reverse);
		if (reverse == temp) {
			System.out.println("THE NUMBER IS PALINDROME:");
		} else {
			System.out.println("THE NUMBER IS NOT A PALINDROME:");
		}
		sc.close();
	}
}
