package com.Operator;

//Swapping Variables with Bitwise Operators
import java.util.Scanner;

public class SwappingVar {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a value:");
		int a = sc.nextInt();
		System.out.println("Enter b value:");
		int b = sc.nextInt();
		
//	***************GIVEN VALUES*********************
		int originalA = a;
		int originalB = b;
		
		System.out.println("BITWISE OPERATOR:");
		int andResult = originalA & originalB;
		int orResult = originalA | originalB;
		
		System.out.println("a=" + originalA + "\nb=" + originalB);
		a = originalA + originalB;
		b = a - originalB;
		a = a - b;
		System.out.println("After swapping:");
		System.out.println("a = " + a);
		System.out.println("b = " + b);
		
		System.out.println("THE VALUE OF AND OPERATOR: " + andResult);
		System.out.println("THE VALUE OF OR OPERATOR: " + orResult);
		sc.close();
	}

}
