package com.javaintro;
import java.util.Scanner;
public class OnlineBankingSystem {
	
	static void Acc_Number() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Account Num: ");
		long num=sc.nextLong();
		System.out.println("Account Number: "+num);
		Holder_Name();
		sc.close();
	}
	static void Holder_Name() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Acc_Holder Name: ");
		String Name=sc.next();
		System.out.println("Account Holder_Name: "+Name);
		Intial_Balance(0.0);
		sc.close();
	}
	static void Intial_Balance(double balnce) {
		System.out.println("Initial Acc_Balance: "+balnce);
		Deposit(balnce); 
	
	}
	
	static void Deposit(double b) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Deposit Amount: ");
		double dspt=sc.nextDouble();
		double a= (dspt+b);
		System.out.println("Deposited Amount: "+a);
		Check_Balance(a);
		
		sc.close();	
	}
	
	static void Check_Balance(double b) {	
		System.out.println("Check_Balance: "+b);
		Withdraw(b);
	}
	
	static void Withdraw(double b) {
	 	Scanner sc=new Scanner(System.in);
	 	
	 	System.out.println("Enter Withdraw Amount: ");
		double Wthdrw=sc.nextDouble();
		System.out.println("Withdrawal Amount: "+Wthdrw);
		if(Wthdrw>b) {
			System.out.println("InSufficient Funds in Your Account: ");
		}
		else {
			System.out.println("Your Transaction is Successfull: ");
			double c=b-Wthdrw;	
			System.out.println("Remaining Amount: "+c);
			Interest(c);
		}
	
		sc.close();
	}
	static void Interest(double c) {
	 	Scanner sc=new Scanner(System.in);
	 	System.out.println("Interest Percentage: ");
		double intrst = sc.nextDouble();
		System.out.println("Interest Percentage: "+intrst);
		System.out.println("Months Of Interest: ");
		double t= sc.nextDouble();
	 	System.out.println("Months Of Interest: "+t);
		double d1= (c*t*(intrst)/100);
		System.out.println("CALCULATED INTERSET: "+d1);
		double e=d1+c;
		System.out.println("Amount After Adding Interest: "+e);
	
		sc.close();
	}

	public static void main(String[] args) {
		
		Acc_Number();
	}

}
