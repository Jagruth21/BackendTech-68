package com.javaintro;

public class Customer {							
	static int chocolate=15;
	static int Cookie=10;
	 static int Amount=450;
	
	public static void main(String[] args) {
		int Choco=10*15;
		int Cook=5*10;
		int Amt= Amount-(Choco+Cook);
		System.out.println("Chocolates Price= "+Choco);
		System.out.println("Cookies Price= "+Cook);
		System.out.println("Reamining Amount= "+Amt);
		
	}

}
