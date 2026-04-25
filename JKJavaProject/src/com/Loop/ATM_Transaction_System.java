package com.Loop;

import java.util.Scanner;

public class ATM_Transaction_System {

	static double withdraw;
	static double deposit = 0;
	static double Amount = 0;
	static double temp;
	static double D_Amt;
	static String ATM;
	static double Interest=2.67;
		
	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String yn = " ";
		do {
			ATM = "════════ TRANSACTION LIST ════════\n" + "CASH DEPOSIT\n" + "CASH WITHDRAWAL\n" + "ACCOUNT TYPE \n"
					+ "BALANCE ENQUIRY";
			System.out.println("WELCOME!!");
			System.out.println("-----------------------------------------");
			System.out.println("👉 ENTER 1️  FOR CURRENT ACCOUNT TYPE ");
			System.out.println("👉 ENTER 2  FOR SAVINGS ACCOUNT TYPE ");
			System.out.println("-----------------------------------------");
			String Check_AccType = sc.next();
//			System.out.println("ENTER AMOUNT:");
//			 double Amount=sc.nextDouble();
//			 System.out.println("BALANCE AMOUNT: "+Amount);
			switch (Check_AccType) {
			case "1" -> {
				System.out.println("CURRENT ACCOUNT:");
				do {
					System.out.println("-----------------------------------------");
					System.out.println("👉 ENTER 1️  FOR DEPOSIT AMOUNT");
					System.out.println("👉 ENTER 2️  FOR WITHDRAW AMOUNT");
					System.out.println("👉 ENTER 3️  FOR BALANCE ENQUIRY");
					System.out.println("👉 ENTER 4️  FOR EXIT");
					System.out.println("-----------------------------------------");
					String Current_Acc = sc.next();
					switch (Current_Acc) {
					case "1" -> {
						System.out.println("ENTER DEPOSIT AMOUNT: ");
						double D_Amt = sc.nextDouble();
						Amount += D_Amt;
						System.out.println("THE AMOUNT: " + Amount);
					} // NESTED INNER CASE 1 CLOSED TAG
					case "2" -> {
						System.out.println("ENTER WITHDRAW AMOUNT: ");
						withdraw = sc.nextDouble();
						temp = Amount - withdraw;
						if (Amount >= withdraw) {
							Amount -= withdraw;
							System.out.println("YOUR TRANSACTION IS SUCCESSFULL:  " + temp);
						} else {
							System.out.println("INSUFFICIENT BALNACE!! YOUR BALANCE AMOUNT IS: " + temp);
						}
					} // NESTED INNER CASE 2 CLOSED TAG
					case "3" -> {
						System.out.println("CURRENT BALANCE: " + Amount);
					} // NESTED INNER CASE 3 CLOSED TAG
					case "4" -> {
						System.out.println("======THANK YOU FOR USING ATM======");
						return;
					}
					} // NESTED SWITCH CLOSED TAG
					System.out.println("\"🛒 DO YOU WANT TO CONTINUE..? 👉 PRESS Y FOR YES | N FOR NO\"");
					yn = sc.next();
				} while (yn.equalsIgnoreCase("Y"));
				return;

			} // CASE 1 CLOSED TAG

			case "2" -> {
				System.out.println("SAVINGS ACCOUNT:");
				do {
					System.out.println("-----------------------------------------");
					System.out.println("👉 ENTER 1️  FOR DEPOSIT AMOUNT");
					System.out.println("👉 ENTER 2️  FOR WITHDRAW AMOUNT");
					System.out.println("👉 ENTER 3️  FOR BALANCE ENQUIRY");
					System.out.println("👉 ENTER 4  FOR INTEREST ENQUIRY");
					System.out.println("👉 ENTER 5  FOR EXIT");
					System.out.println("-----------------------------------------");
					String Saving_Acc = sc.next();
					switch (Saving_Acc) {
					case "1" -> {
						System.out.println("ENTER DEPOSIT AMOUNT: ");
						double D_Amt = sc.nextDouble();
						Amount += D_Amt + deposit;
						System.out.println("THE AMOUNT: " + Amount);
					} // NESTED INNER CASE 1 CLOSED TAG
					case "2" -> {
						System.out.println("ENTER WITHDRAW AMOUNT: ");
						withdraw = sc.nextDouble();
						temp = Amount - withdraw;
						if (Amount >= withdraw) {
							Amount -= withdraw;
							System.out.println("YOUR TRANSACTION IS SUCCESSFULL: " + temp);
						} else {
							System.out.println("INSUFFICIENT BALNACE!! YOUR BALANCE AMOUNT IS: " + Amount);
						}
					} // NESTED INNER CASE 2 CLOSED TAG
					case "3" -> {
						System.out.println("CURRENT BALANCE: " + Amount);
					}
					case "4" -> {
					    System.out.println("ENTER NUMBER OF MONTHS:");
					    int months = sc.nextInt();

					    // Monthly Interest Calculation
					    double interestAmt = (Amount * Interest * months) / (100 * 12);

					    Amount += interestAmt;

					    System.out.println(" INTEREST ADDED: " + interestAmt);
					    System.out.println(" UPDATED BALANCE: " + Amount);
					}

					case "5" -> {
						System.out.println("======THANK YOU FOR USING ATM======");
						return;
					}
					}// Nested Switch Case Closed Loop
					System.out.println("\"🛒 DO YOU WANT TO CONTINUE..? 👉 PRESS Y FOR YES | N FOR NO\"");
					yn = sc.next();
				} while (yn.equalsIgnoreCase("Y"));
				return;

			} // CASE 2 CLOSED TAG

			} // MAIN SWITCH CLOSED TAG

			System.out.println("\"🛒 DO YOU WANT TO CONTINUE..? 👉 PRESS Y FOR YES | N FOR NO\"");
			yn = sc.next();
		} while (yn.equalsIgnoreCase("Y"));
		sc.close();
	}
}
