package com.Arrays;

import java.util.Scanner;

public class ShiftpPosition {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int arr[] = { 10, 20, 30, 40, 50 };
		System.out.print("Enter number of positions to shift: ");
		int n = sc.nextInt();
		int len = arr.length;
		n = n % len;
		for (int i = 0; i < n; i++) {
			int first = arr[0];
			for (int j = 0; j < len - 1; j++) {
				arr[j] = arr[j + 1];
			}
			arr[len - 1] = first;
		}
		System.out.println("After Left Shift:");
		for (int i = 0; i < len; i++) {
			System.out.print(arr[i] + " ");
		}

		sc.close();
	}
}
