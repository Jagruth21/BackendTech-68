package com.constructors;

public class BankAccount {
	long Accno;
	String CustName;
	double Amount;

	BankAccount() {
		System.out.println("****** NO ARG CONSTRUCTOR:*******");
		Display();
	}

	BankAccount(long Accno) {
		this();
		System.out.println("****** ONE ARG CONSTRUCTOR:********");
		this.Accno = Accno;		
		Display();
	}

	BankAccount(long Accno, String CustName) {
		this(1234567890);
		System.out.println("****** TWO ARGS CONSTRUCTOR:*******");
		this.Accno = Accno;
		this.CustName = CustName;
		Display();
		}

	BankAccount(long Accno, String CustName, double Amount) {
		
		this(1234567890,"KISHORE");
		System.out.println("***** THREE ARGS CONSTRUCTOR:******");
		this.Accno = Accno;
		this.CustName = CustName;
		this.Amount = Amount;
		Display();
	}
	
	public static void main(String[] args) {
		BankAccount B1 = new BankAccount(1234567890,"kishore",2000000);
	
	}

	void Display() {
		System.out.println("ACCOUNT NUMBER: " + Accno);
		System.out.println("CUSTOMER NAME: " + CustName);
		System.out.println("AMOUNT: " + Amount);
	}
}
