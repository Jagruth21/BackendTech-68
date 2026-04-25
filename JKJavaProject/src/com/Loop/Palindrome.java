package com.Loop;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
			System.out.println("Enter a Name:");
			String name = sc.nextLine();
			String temp = name;     		// store original string
			String reverse =" ";  		// to store reversed string
			int i = name.length() - 1;
			while (i >= 0) {
				reverse = reverse + name.charAt(i);		 // reverse string
				i--;
			}
			System.out.println("REVERSE OF PALINDROME STRING IS: "+reverse);
			if (reverse.equals(temp)) {
				System.out.println("THE STRING IS PALINDROME");
			} else {
				System.out.println("THE STRING IS NOT A PALINDROME");
			}		
			sc.close();
		
	}
}
