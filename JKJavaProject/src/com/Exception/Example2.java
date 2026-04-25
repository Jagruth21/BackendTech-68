package com.Exception;

import java.util.Scanner;

public class Example2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[]= {1,2,3,4,5};		
		try {
			System.out.println("Enter Index Position: ");
			int pos=sc.nextInt();
			int a=arr[pos];
			System.out.println("Enter a String Format: ");
			String b=sc.next();
			int c=Integer.parseInt(b);
			System.out.println(c/a);
			
		}catch(Exception e) {
			System.err.println(e.getMessage());
			e.printStackTrace();
		}
		finally {
			System.out.println("Finalised Called");
		}
		sc.close();
	}
}
