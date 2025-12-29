package com.constructors;

import java.util.Scanner;

public class ArithmeticOperation {

	static double BasicSalary;
	static double Bonus;
	static double Deduction;
	static double TotalWorkingDays;
	static double DaysWorked;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Basic_Salary: ");
		BasicSalary = sc.nextDouble();
		System.out.println("Enter Bonus: ");
		Bonus = sc.nextDouble();
		double GrossSalary = BasicSalary + Bonus;
		System.out.println("Enter Gross_Salary: " + GrossSalary);

		System.out.println("Enter Deduction: ");
		Deduction = sc.nextDouble();
		double NetSalary = GrossSalary - Deduction;
		System.out.println("Enter Net_Salary: " + NetSalary);

		System.out.println("Enter TotalWorkingDays: ");
		TotalWorkingDays = sc.nextDouble();
		double PerDaySalary = BasicSalary / TotalWorkingDays;
		System.out.println("Enter Per_Day_Salary: " + PerDaySalary);

		System.out.println("Enter DaysWorked: ");
		DaysWorked = sc.nextDouble();
		double EarnedSalary = PerDaySalary * DaysWorked;
		System.out.println("Enter Earned_Salary: " + EarnedSalary);

		int RemainingDays = (int)(TotalWorkingDays % DaysWorked);
		System.out.println("Enter Remaining_Days: " + RemainingDays);

		sc.close();
	}

}
