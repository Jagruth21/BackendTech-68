package com.Loop;

import java.util.Scanner;

public class Check_Prime {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER A NUMBER TO CHECK PRIME NUMBER OR NOT: ");
		int a = sc.nextInt();
		int count = 0;
		for (int i = 1; i <= a; i++) {
			if (a % i == 0) {
				count++;
			}
		}
		if (count == 2) {
			System.out.println("IT IS A PRIME NUMBER:");
		} else {
			System.out.println("IT IS NOT A PRIME NUMBER:");
		}
		sc.close();
	}

}
