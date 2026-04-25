package com.Arrays;

public class RowExchange {

	public static void main(String[] args) {
		int arr[][] = { { 1, 2 }, { 3, 4 } };
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println(" ");
		}

		System.out.println("----");

		int temp = 0;
		for (int i = 0; i < arr.length;i++) {
			for (int j = 0; j < arr.length;j++) {
				temp = arr[i][j];
				arr[i][j] = arr[j][i];
				arr[j][i] = temp;

			}
			break;
		}

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println(" ");
		}
	}
}
