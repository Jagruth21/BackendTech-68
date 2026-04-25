package com.Application;

import java.util.Scanner;

public class ATM_Driver {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("════════ WELCOME TO ATM ════════");
		ATM_Logic atm = new ATM_Logic();
		int choice;

		do {
			System.out.println("--------------------------------");
			System.out.println("1. Create Account");
			System.out.println("2. Banking");
			System.out.println("3. Display User");
			System.out.println("4. Exit");
			System.out.println("--------------------------------");
			System.out.println("Enter Your Choice:");

			choice = sc.nextInt();

			switch (choice) {

			case 1:
				atm.createAccount();
				break;

			case 2:
				   if(!atm.isAccountCreated()) {
				        System.out.println("Please create an account first!");
				        break;   // return to main menu
				    }
				System.out.println("--------------------------------");
				System.out.println("*****Banking Menu*****");
				System.out.println("1. Deposit");
				System.out.println("2. Withdraw");
				System.out.println("3. Check Balance");
				System.out.println("4. Change PIN");
				System.out.println("5. Mini Statement");
				System.out.println("--------------------------------");

				int option = sc.nextInt();

				switch (option) {
				case 1:
					atm.deposit();
					break;

				case 2:
					atm.withdraw();
					break;

				case 3:
					atm.checkBalance();
					break;

				case 4:
					atm.changePin();
					break;
				case 5:
					atm.ministatement();
				    break;

				default:
					System.out.println("Invalid Option");
				}
				break;

			case 3:

			    if(!atm.isAccountCreated()) {
			        System.out.println("Please create an account first!");
			        break;
			    }

			    atm.displayUser();
			break;

				
			case 4:
				System.out.println("════════════════════════════════════════════");
				System.out.println("         ThankYou For Using ATM    ");
				System.out.println("════════════════════════════════════════════");

				break;

			default:
				System.out.println("Invalid Choice");
			}

		} while (choice != 4);
	}

}
