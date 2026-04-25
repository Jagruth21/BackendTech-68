package com.Loop;

import java.util.Scanner;

public class Non_Zeros {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number: ");
		long a=sc.nextLong();
		long rem=0;
		String res=" ";
		while(a!=0) {
			rem=a%10;			// reminder
			if(rem!=0) {
				res=rem+res;			
			}
			a=a/10;		//quotient	
		}
		System.out.print(res);
		sc.close();		
	}
}
