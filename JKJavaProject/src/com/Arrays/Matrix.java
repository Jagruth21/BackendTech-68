package com.Arrays;

import java.util.Scanner;

public class Matrix {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 9 Elements for Matrix: ");
		int[][] matrix = new int[3][3]; // 3x3 matrix
		int row[] = new int[3];
		int col[] = new int[3];
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				matrix[i][j] = sc.nextInt();
			}
		}
		System.out.println("------The Given Matrix is:------");
		for (int i = 0; i < 3; i++) { // row
			for (int j = 0; j < 3; j++) { // column
				System.out.print(matrix[i][j] + " ");
			}
			System.out.println();
		}

		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (matrix[i][j] == 0) {
					row[i] = 1;
					col[j] = 1;
				}
			}
		}
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (row[i] == 1) {
					matrix[i][j] = 0;
				}
			}
		}
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (col[j] == 1) {
					matrix[i][j] = 0;
				}
			}
		}
		System.out.println("------The Resulted Matrix is:------");
		for (int i = 0; i < 3; i++) { // row
			for (int j = 0; j < 3; j++) { // column
				System.out.print(matrix[i][j] + " ");
			}
			System.out.println();
		}

		sc.close();
	}
}
