package com.javaintro;

public class WrapperObjetDT {

	public static void main(String[] args) {
		Byte a=(byte) 256;		
		Short b=99;
		Integer c=999;
		Long d=7667L;
		Character e=120;
		
	System.out.println(a);	
	System.out.println(b);
	System.out.println(c);
	System.out.println(d);
	System.out.println(e);
	
	System.out.println("******AUTO UNBOXING*******");
	Integer f=90;		//Auto Unboxing
	int a1=f;
	System.out.println(a1);
	
	
	System.out.println("******AUTO BOXING*******");
	
	int b1='E';			//Auto Boxing
	Integer g=b1;
	System.out.println(g);
	
	
	String j="789";
	String j1="1";
			int k=Integer.parseInt(j);
			int k1=Integer.parseInt(j1);
			System.out.println("*********CONVERSION OF STRING TO INT*********");
			System.out.println(k1+k);
			System.out.println("*********ADDING STRING + INT*********");
	System.out.println(j+j1);
	}
	
	

}
