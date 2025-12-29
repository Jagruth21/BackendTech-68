package com.javaintro;

public class Employee {

	void world1() {
		System.out.println("Instance Method 1");
		world2();
	}

	void world2() {
		System.out.println("Instance Method 2");
		world3();
	}

	static void world3() {
		System.out.println("Static Method 1");
		world4();
	}

	static void world4() {
		System.out.println("Static Method 2");
	}

	{
		world1();
	}

//	static{
//      world3();	
//	}
	void main(String[] args) {

	}

}
