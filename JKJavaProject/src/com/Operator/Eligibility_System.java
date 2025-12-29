package com.Operator;

import java.util.Scanner;

public class Eligibility_System {
	static double Basic_Salary;
	static double Bonus;
	static double Deduction;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Basic_Salary: ");
		Basic_Salary = sc.nextDouble();
		System.out.println("Enter Bonus: ");
		Bonus = sc.nextDouble();
		double Gross_Salary = Basic_Salary + Bonus;
		System.out.println("Enter Gross_Salary: " + Gross_Salary);

		System.out.println("Enter Deduction: ");
		Deduction = sc.nextDouble();
		double Net_Salary = Gross_Salary - Deduction;
		System.out.println("Enter Net_Salary: " + Net_Salary);

		System.out.println("Enter Employee Experience:");
		int exp = sc.nextInt();
		if (exp >= 3) {
			System.out.println("Employee have " + (exp) + "yrs of Experience:");
		} else {
			System.out.println("Employee don't have 3yrs of Experience:");
		}

		if (Net_Salary > 30000) {
			System.out.println("Employee Salary is GreaterThan 30k per month:");
		} else {
			System.out.println("Employee Salary is LesserThan 30k per month:");
		}
		System.out.println("Are You Permanent Employee:");
		String emp = sc.next();
		if (emp.equals("yes") && exp > 3) {
			System.out.println("Employee is Permanent and has " + (exp) + " of Experience:");
		} else {
			System.out.println("Employee is not a Permanent and has " + (exp) + " Experience:");
		}
		System.out.println("Are You Permanent Employee:");
		String emp1 = sc.next();
		if (emp1.equals("yes") || exp > 5) {
			System.out.println("Employee is Permanent and has " + (exp) + " of Experience:");
		} else {
			System.out.println("Employee is not a Permanent and only " + (exp) + " of Experience:");
		}

		System.out.println("Increased Bonus: " + (Bonus += 1000));

		System.out.println("Employee Experience: " + (++exp));

		System.out.println("Employee Eligibility Status: ");
		String elgb = (Net_Salary >= 30000) ? "The Employee Is Eligible: " : "The Employee Is Not Eligible: ";
		System.out.println(elgb);
		sc.close();
	}

}
