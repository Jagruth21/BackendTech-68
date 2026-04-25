package com.Operator;

import java.util.Scanner;

public class About_To_Know {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Full_Name: ");
		String F_Name = sc.next();
		String L_Name = sc.next();
		System.out.println("FULL NAME IS: " + F_Name + " " + L_Name);
		System.out.println("Enter Your AGE: ");
		byte age = sc.nextByte();
		System.out.println("AGE IS: " + age);
		System.out.println("Do you have Siblings: Please Enter Numbers");
		int Sib = sc.nextInt();
		if (Sib >= 1) {
			System.out.println("Ohh noooo!! you have " + ((Sib)) + " Siblings:");
		} else if (Sib < 0) {
			System.out.println("Siblings are:" + (Sib));
		} else {
			System.out.println("Thank God You Don't have SIBLINGS:");
		}
		System.out.println("I Have a question For U!!,can I ask??:If Please Enter Yes/No");
		String lv = sc.next();
		if (lv.equals("yes")) {
			System.out.println("Do u have a lvr?? Please Enter Yes/No");
		}
		String lvr = sc.next();
		if (lvr.equals("yes")) {
			System.out.println("SORRY FOR THE INTERUPTION!!!");
			System.out.println("May I know the reason: ");
			sc.nextLine();
			String Rsn = sc.nextLine();
			System.out.println("Reason: " + Rsn);
		} else {
			System.out.println("Ok Then I'll ask a question ??:If Please Enter Yes/No");
		}
		
		String Ques = sc.next();
		if (Ques.equals("yes")) {
			System.out.println("Why You don't have a lvr till now??");
			System.out.println("Tell me Truth!!, regarding above question: ");
			sc.nextLine();
			String Rsn = sc.nextLine();
			System.out.println("Reason: " + Rsn);
		} else if(Ques.equals("no")) {
			System.out.println("Ok Then!! THANKYOU...");
		}
		else {
			System.out.println("OK!! Fine");
		}	
		System.out.println("Do You wana share Your Mobile Number With me!!If Please Enter Yes/No");
		String M_Num = sc.nextLine();
		if (M_Num.equals("yes")) {
			System.out.println("Enter Your Mobile Number: ");
			String M_Num1 = sc.next();
			System.out.println("ThankYou for Share Your Mobile Number: " + M_Num1);
		}
		else {
			System.out.println("It's FINE!!!!");
		}
		System.out.println(
				"---------IF YOU HAVE ANY QUERIES REGARDING THIS SCENARIO! PLASE CONATACT: 800080*****--------");
		System.out.println("------THANK YOU FOR SHARING INFO TO ME------");
		sc.close();
	}
}
