package com.Operator;

import java.util.Scanner;

public class Personal_Info {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Your Full Name: ");
		String Name=sc.next();
		System.out.println("Enter Your Father Name: ");
		String F_Name=sc.next();
		System.out.println("Enter Your Mother Name: ");
		String M_Name=sc.next();
		System.out.println("Enter Your Age: ");
		int age=sc.nextInt();
		System.out.println("Enter Your Gender:");
		char Gen=sc.next().charAt(0);
		System.out.println("Enter Your DOB:");
		String DOB=sc.next();
		System.out.println("Enter Your ADDR:");
		String ADDR=sc.next();
		System.out.println("Enter Your MobileNum:");
		long M_Num=sc.nextLong();
		System.out.println("Enter Your Mail_Id:");
		String E_MId=sc.next();
		System.out.println("Enter Siblings You have:");
		int Sib=sc.nextInt();
	
		System.out.println("FULL_NAME(as per aadhar): "+Name);
		System.out.println("FATHER_NAME: "+F_Name);
		System.out.println("MOTHER_NAME: "+M_Name);
		System.out.println("AGE: "+age);
		System.out.println("GENDER: "+Gen);
		System.out.println("DOB: "+DOB);
		System.out.println("ADDRESS: "+ADDR);
		System.out.println("MOBILE_NO: "+M_Num);
		System.out.println("MAIL_ID: "+E_MId);
		if(Sib>=1) { System.out.println("Siblings are:"+(Sib));
		}else if(Sib<0) { System.out.println("Siblings are:"+(Sib));
		}else { System.out.println("NO SIBLINGS:");
		}
		
		
		
		
		sc.close();
	}
}
