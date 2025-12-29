package com.javaintro;

public class Mobile {
	
//	@Override
//	protected void finalize() throws Throwable {
//		System.out.println("Finalized method called !!");
//	}

	void hello() {
		System.out.println("Hello method !!");
		Mobile m1=new Mobile(); //Object created inside a method
	}
	void main(String[] args) {
		Mobile m1=new Mobile();
		Mobile m2=new Mobile();
		Mobile m3=new Mobile();
		
		m1=null; //Nullify the Objects
		m2=m3;  //Re-Assinging the objects
		new Mobile(); //Anonymous Object
		hello();
		
		//System.gc(); //Runs the garbage collector in the Java Virtual Machine
		Runtime.getRuntime().gc();	//Runs the garbage collector in the Java Virtual Machine
		
		
	System.out.println(m1);
	System.out.println(m2);
	System.out.println(m3);
	}

}
