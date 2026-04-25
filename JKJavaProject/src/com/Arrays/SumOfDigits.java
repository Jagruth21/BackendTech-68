package com.Arrays;

import java.util.Scanner;

public class SumOfDigits {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Elements Size:");
		int n = sc.nextInt();
		int arr[] = new int[n];
		System.out.println("Enter TargetSum:");
		int targetsum = sc.nextInt();
		System.out.println("Enter array elements:");
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] + arr[j] == targetsum) {
					System.out.println("The Sum of Digits is: "+arr[i] + "+" + arr[j] + "=" + targetsum);
				}
			}
			if(arr[i]==arr[i]) {
			continue;	
			}
		}
	}
}
