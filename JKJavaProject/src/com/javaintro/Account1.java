package com.javaintro;

import java.util.Scanner;

public class Account1 {
	static long Accountno = 2002332116l;
	static String name = "JAGRUTH";
	static int Amount = 70000;
	static int withdraw;
	static int deposit;
	static int balance_amt;
	static int total_amount;
	static int interest;
	static double a;

	static void details() {
		System.out.println("********BANK ACCOUNT DETAILS*********");
		System.out.println("ACCOUNT NO: " + Accountno);
		System.out.println("NAME: " + name);
		System.out.println("AMOUNT: " + Amount);

		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER WITHDRAW AMOUNT: ");
		withdraw = sc.nextInt();
		System.out.println("Withdraw_Amount: " + withdraw);
		balance_amt = (Amount - withdraw);
		System.out.println("BALANCE AFTER WITHDRAW: " + balance_amt);

		System.out.println("ENTER DEPOSIT AMOUNT: ");
		deposit = sc.nextInt();
		System.out.println("Depposit_Amount: " + deposit);
		balance_amt = (balance_amt + deposit); //
		System.out.println("BALANCE AFTER DEPOSIT: " + balance_amt);
		withdraw1();
		sc.close();

	}

	static void withdraw1() {
		Scanner sc = new Scanner(System.in);
		withdraw = sc.nextInt();

		if (withdraw > balance_amt) {

			System.out.println("InSufficiet Funds");
			System.out.println("Balance Amount In Account: " + balance_amt);
		} else {

			balance_amt = balance_amt - withdraw;
			System.out.println("Your Withdraw Amount is Successful");
			System.out.println("REMAINING BALANCE_AMT: " + balance_amt);

		}
		interest();
		sc.close();
	}

	static void interest() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Interser Percentage: ");
		int intrst = sc.nextInt();
		int t = 3;
		a = (balance_amt * t * (intrst) / 100);
		System.out.println("CALCULATED INTERSET: " + a);
		// double interest=a;
		total_amount();
		sc.close();
	}

	static void total_amount() {

		double intrst1 = a + balance_amt;

		System.out.println("THE TOTAL AMOUNT WITH INTEREST: " + intrst1);
	}

	public static void main(String[] args) {

		details();
//		Account1 j=new Account1();
//		j.withdraw1();

	}

}
