package com.javaintro;

public class Vehicle {
	
	@Override
	protected void finalize() throws Throwable {
		System.out.println("Finalized method called !!");
	}
	
	static void car() {
		System.out.println("Instance Method Called !!");
		Vehicle v1=new Vehicle();
	}

	public static void main(String[] args) {
		Vehicle v1=new Vehicle();
		Vehicle v2=new Vehicle();
		Vehicle v3=new Vehicle();
		Vehicle v4=new Vehicle();
		
		v1=null; // Nullify object
		v2=v3; //Re-assign  object
//		
		car(); // calling a method inside the method
//		
		new Vehicle(); // Anonymous Object
//		
//		System.gc(); // Calling Garbage
		Runtime.getRuntime().gc();	//calling Garbage
		System.out.println(v1);
		System.out.println(v2);
		System.out.println(v3);
		System.out.println(v4);

	}

}
