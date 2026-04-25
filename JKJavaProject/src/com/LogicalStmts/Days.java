package com.LogicalStmts;

import java.util.Scanner;

public class Days {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter A Value: ");
		int days=sc.nextInt();
		d(days);
		System.out.println(d(days));
		sc.close();
	}
	static String d(int days){
		return switch(days) {
		case 1 -> "MONDAY";
		case 2 -> "TUESDAY";
		case 3 -> "WEDNESDAY";
		case 4 -> "THURSDAY";
		case 5 -> "FRIDAY";
		case 6 -> "SATURDAY";
		case 7 -> "SUNDAY";
		default -> "INVALID DAY";
		};
	}
}
