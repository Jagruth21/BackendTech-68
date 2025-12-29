package com.javaintro;
import java.util.Scanner;

public class Student {
		
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String nm=sc.next();
		String nm1=sc.next();
		byte ag=sc.nextByte();
		short rno=sc.nextShort();
		int lid=sc.nextInt();
		long pno=sc.nextLong();
		char gd=sc.next().charAt(0);
		String gm=sc.next();
		String FN=sc.next();
		String MN=sc.next();
		String AD=sc.next();
		float HT=sc.nextFloat();
		double WT=sc.nextDouble();
		boolean NT=sc.nextBoolean();
		sc.close();
		
		getName(nm,nm1);
		getAge(ag);
		getRollNum(rno);
		getLibraryId(lid);
		getPhone(pno);
		getGender(gd);
		getgmail(gm);
		getFatherNm(FN);
		getMotherNm(MN);
		getAddress(AD);
		getHeight(HT);
		getWeight(WT);
		getNationality(NT);
	}
	static void getName(String Fname,String Lname) {
		System.out.println("Enter First Name: "+Fname+" "+Lname);		
	}
	static void getAge(Byte age) {
		System.out.println("Enter Age: "+age);		
	}
	static void getRollNum(short Rollno) {
		System.out.println("Enter Rollno: "+Rollno);		
	}
	static void getLibraryId(int Lid) {
		System.out.println("Enter LibraryId: "+Lid);		
	}
	static void getPhone(long phn) {
		System.out.println("Enter Phn Num: "+phn);		
	}
	static void getGender(char Gen) {
		System.out.println("Enter Gender: "+Gen);		
	}
	static void getgmail(String mail) {
		System.out.println("Enter GMail: "+mail);		
	}
	static void getFatherNm(String fn) {
		System.out.println("Enter Father Name: "+fn);		
	}
	static void getMotherNm(String mn) {
		System.out.println("Enter Mother Name: "+mn);		
	}
	static void getAddress(String add) {
		System.out.println("Enter Address: "+add);		
	}
static void getHeight(float ht) {
System.out.println("Enter Height: "+ht);		
}
static void getWeight(double wt) {
	System.out.println("Enter Weight: "+wt);		
}
static void getNationality(boolean nt) {


	if(nt){	
		System.out.println("Enter Nationality: INDIAN");
	}
	else {
			System.out.println("NOT AN INDIAN");		}
				
	}
	
}



