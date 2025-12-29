package com.javaintro;
import java.util.Scanner;
public class SameMethod {

	public static void main(String[] args) {
		SameMethod S=new SameMethod();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a ASCII:");
		int a=sc.nextInt();
		S.ASCII(a);
		char b=sc.next().charAt(0);
		S.ASCII(b);
		sc.close();
	}
	int ASCII(int a) {
		System.out.println("ENTER A NUMBER: "+(char)(a));
		return a;
	}
	char ASCII(char b) {
		System.out.println("ENTER A CHARACTER: "+(int)(b));
		return b;
		
	}

}
