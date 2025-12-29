package com.javaintro;
import java.util.Scanner;
public class BankAcc {
	static int nextAccount_num =1234121;
	static int Account_num;
	static String Name;
	static double Amount;
	static long Phn_Num; 
	
	static void Account() {
		Account_num=nextAccount_num;
		nextAccount_num++;
		Scanner sc=new Scanner(System.in);
		System.out.println("Account Details:");
		System.out.println("Account Num= "+Account_num);
		Name=sc.nextLine();
		Amount=sc.nextDouble();
		Phn_Num=sc.nextLong();
		System.out.println("Name= "+Name);
		System.out.println("Amount= "+Amount);
		System.out.println("Phn_Num= "+Phn_Num);
		Account();
		sc.close();
	}
	
	public static void main(String[] args) {
	Account();
		
	
	}

}
