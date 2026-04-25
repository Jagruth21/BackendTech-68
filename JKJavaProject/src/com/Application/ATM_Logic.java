package com.Application;

import java.util.Scanner;

public class ATM_Logic implements ATM_Operations{


	    private Scanner sc = new Scanner(System.in);
	    private Account_Details acc = new Account_Details();
	    private boolean accountCreated = false;
	    private String transactions = "";

	    public boolean isAccountCreated() {
	        return accountCreated;
	    }
	    
	    @Override
	    public void createAccount() {

	        if (accountCreated) {
	            System.out.println("Account already exists!");
	            return;
	        }
	        
	        System.out.println("--------------------------------");
	        System.out.println("Enter Account Number:");
	        acc.setAccountNo(sc.nextLong());

	        System.out.println("Enter Name:");
	        acc.setName(sc.next());

	        System.out.println("Set 4 Digit PIN:");
	        acc.setPin(sc.nextInt());
	 
	        System.out.println("Enter Initial Balance:");
	        acc.setBalance(sc.nextDouble());

	        accountCreated = true;
	        
	        System.out.println("--------------------------------");
	        System.out.println("Account Created Successfully!");

	    }

	    @Override
	    public void displayUser() {
	        if (!accountCreated) {
	            System.out.println("No account found!");
	            return;
	        }
	        System.out.println("--------------------------------");
	        System.out.println("Account No: " + acc.getAccountNo());
	        System.out.println("Name: " + acc.getName());
	        System.out.println("Balance: " + acc.getBalance());
	        System.out.println("--------------------------------");

	    }

	    private boolean validatePin() {

	        if (!accountCreated) {
	            System.out.println("Please create account first!");
	            return false;
	        }

	        System.out.println("Enter PIN:");
	        int enteredPin = sc.nextInt();

	        if (enteredPin == acc.getPin()) {
	            return true;
	        } else {
	            System.out.println("Incorrect PIN! Please Enter Valid PIN!!");
	            return false;
	        }
	    }

	    @Override
	    public void deposit() {
	        if (validatePin()) {

	            System.out.println("Enter Amount to Deposit:");
	            double amount = sc.nextDouble();

	            if (amount > 0) {
	                acc.setBalance(acc.getBalance() + amount);
	                transactions += "Deposited: " + amount + "\n";
	    	        System.out.println("--------------------------------");
	                System.out.println("Updated Balance: " + acc.getBalance());
	    	        System.out.println("--------------------------------");
	                System.out.println("Amount Deposited Successfully");
	            } else {
	                System.out.println("Please Enter Valid Amount!!");
	            }
	        }
	    }

	    @Override
	    public void withdraw() {
	        if (validatePin()) {

	            System.out.println("Enter Amount to Withdraw:");
	            double amount = sc.nextDouble();

	            if (amount <= acc.getBalance()) {
	                acc.setBalance(acc.getBalance() - amount);
	                transactions += "Withdrawn: " + amount + "\n";
	    	        System.out.println("--------------------------------");
	                System.out.println("Remaining Balance: " + acc.getBalance());
	    	        System.out.println("--------------------------------");
	                System.out.println("Withdrawal Successful!!");
	            } else {
	                System.out.println("Insufficient Funds!!Please Check The Balance!!");
	            }
	        }
	    }

	    @Override
	    public void checkBalance() {
	        if (validatePin()) {
		        System.out.println("--------------------------------");
	            System.out.println("Current Balance: " + acc.getBalance());
		        System.out.println("--------------------------------");

	        }
	    }

	    @Override
	    public void changePin() {
	        if (validatePin()) {

	            System.out.println("Enter New PIN:");
	            int newPin = sc.nextInt();

	            acc.setPin(newPin);
		        System.out.println("--------------------------------");
	            System.out.println("PIN Changed Successfully");
		        
	        }
	    }

		@Override
		public void ministatement() {

		    if(!accountCreated) {
		        System.out.println("Please create an account first!");
		        return;
		    }

		    System.out.println("-------- MINI STATEMENT --------");

		    if(transactions.isEmpty()) {
		        System.out.println("No Transactions Yet!");
		    }
		    else {
		        System.out.println(transactions);
		    }
		}
}
	

