package com.Arrays;

public class MaxSum {

	public static void main(String[] args) {
		int matrix[][] = { { 1, 2, 3 }, { 10, 20, 12 }, { 7, 8, 9 } };
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix.length; j++) {
				System.out.print(matrix[i][j] + " ");
			}
			System.out.println();
		}
		int maxrow = 0;
		for (int i = 0; i < matrix.length; i++) {
			int sum = 0;
			for (int j = 0; j < matrix.length; j++) {
				sum = (matrix[i][j]) + sum;

				if (sum > maxrow) {
					maxrow = sum;
				}
			}

		}
		int maxcol = 0;
		for (int j = 0; j < matrix.length; j++) {
			int sum = 0;
			for (int i = 0; i < matrix.length; i++) {
				sum = (matrix[i][j]) + sum;
				if (sum > maxcol) {
					maxcol = sum;
				}
			}
		}
		System.out.println("The MaxRow is: " + maxrow);
		System.out.println("The MaxCol is: " + maxcol);

	}
}
