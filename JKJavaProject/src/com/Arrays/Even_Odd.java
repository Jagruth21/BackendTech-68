package com.Arrays;

import java.util.Scanner;

public class Even_Odd {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter array size: ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		String e = " ";
		String o = " ";
		System.out.println("Enter " + n + " elements:");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
			if (arr[i] % 2 == 0) {
				e += arr[i]+" ";
			} else {
				o += arr[i]+" ";
			}
		}
		System.out.println("EVEN NUMBERS:" + e);
		System.out.println("ODD NUMBERS:" + o);
		sc.close();
	}
}
