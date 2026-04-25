//package com.Loop;
//
//import java.util.Scanner;
//
//public class WrapperToChocolates {
//
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Emter Your Amount: ");
//		int amt = sc.nextInt();
//		System.out.println("Enter No. of Chocoaltes");
//		int choco = sc.nextInt();
//		int wrappercnt=amt/choco;
//		int cc=wrappercnt;
//		while(wrappercnt>=3) {
//			int temp=wrappercnt/3;
//			cc=cc+temp;
//			wrappercnt=wrappercnt%3+temp;
//		}
//		System.out.println("The Reamining Wrappers: "+cc);
//		sc.close();
//	}
//}

package com.Loop;

import java.util.Scanner;

public class WrapperToChocolates {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Your Amount: ");
		int amt = sc.nextInt();

		System.out.println("Enter Cost of One Chocolate: ");
		int chocoCost = sc.nextInt();
		int chocolates = amt / chocoCost;
		int remainingAmt = amt % chocoCost;
		int wrappers = chocolates;
		int extraChocolates = 0;
		while (wrappers >= 3) {
			int temp = wrappers / 3;
			extraChocolates += temp;
			wrappers = wrappers % 3 + temp;
		}
		int totalChocolates = chocolates + extraChocolates;
		System.out.println("Total Chocolates: " + totalChocolates);
		System.out.println("Extra Chocolates From Wrappers: " + extraChocolates);
		System.out.println("Remaining Wrappers: " + wrappers);
		System.out.println("Remaining Amount: " + remainingAmt);

		sc.close();
	}
}
