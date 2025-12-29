package com.javaintro;

class Example1 {
	static int a = 10;
	int b = 20;

	public static void main(String[] args) {
		Example1 e1 = new Example1();
		Example1 e2 = new Example1();
		e1.a = 50;
		e1.b = 60;
		System.out.println(e2.a + "" + e2.b);
	}

}
