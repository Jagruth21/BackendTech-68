package com.Loop;

import java.util.Scanner;

public class PrimeNum_ForLp {

	static boolean checkPrime(int num) {	
		if (num <= 1) {
			return false;
		}
		for (int i = 2; i <= num / i; i++) {
			if (num % i == 0) {			
				return false;
			}
		}
		return true;
	}
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int n = sc.nextInt();
		int altprime=0;
		for (int i = 2; i <= n; i++) {
			if (checkPrime(i)) {
				altprime++;						//alternative prime numbers code
				if(altprime%2!=0) {				
					System.out.print(i +" ");
				}			
			}
		}
		sc.close();
	}
}
