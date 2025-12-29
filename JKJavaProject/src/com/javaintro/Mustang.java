package com.javaintro;

public class Mustang {
	int Mno;
	String Mname;
	double Mprice;
	
	Mustang(){
		System.out.println("***** NO ARGS CONSTRUCTOR: *****");
		Mno=2;
		Mname="Mustang 1969";
		Mprice=1000000.00;
	}
	
	Mustang(int Mno,String Mname,double Mprice){
		System.out.println("***** PARAMETERIZED CONSTRUCTOR: *****");
		this. Mno=Mno;
		this. Mname=Mname;
		this. Mprice=Mprice;
	}
	
	
	
	public static void main(String[] args) {
		Mustang m1=new Mustang();
		m1.Mustang1();
		
		Mustang m2=new Mustang(3,"MUSTANG!!",2000000.00);
		m2.Mustang1();
		
	}
	
	void Mustang1() {
//		System.out.println("DEFAULT CONSTRUCTOR: ");
		System.out.println(Mno);
		System.out.println(Mname);
		System.out.println(Mprice);
	}
}
