package com.javaintro;
import java.util.Scanner;

public class Swapping {

	void main() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Value A: " );
		int a=sc.nextInt();
		System.out.println("Enter Value B: " );
		int b=sc.nextInt();
		
		//int temp;
//		System.out.println("a="+a+"\nb="+b);
//		temp=a;
//		a=b;
//		b=temp;
		System.out.println("********Swapping the Values with variables********");
	 	a=a+b;
		b=a-b;
		a=a-b;
		
//		/*System.out.println("Swapping the Values");*/
	System.out.println("a="+a+"\nb="+b);
//		float c=a%b;
//		System.out.println("Multiply the values");
//		System.out.println("c="+c);
	}

}
