package com.javaintro;

public class Student1 {
	int id;
	String name;
	int age;

	Student1() {
		this(2);
		System.out.println("****** NO ARGS CONSTRUCTOR: *******");
		id = 1;
		name = "JAGRUTH";
		age = 22;
		display();
	}

	Student1(int id) {
		this(3, 23);
		System.out.println("****** ONE ARGS CONSTRUCTOR: ******");
		this.id = id;
		display();
	}

	Student1(int id, int age) {
		this(4, "JACK", 24);
		System.out.println("****** TWO ARGS CONSTRUCTOR: ******");
		this.id = id;
		this.age = age;
		display();
	}

	Student1(int id, String name, int age) {

		System.out.println("****** THREE ARGS CONSTRUCTOR: ******");
		this.id = id;
		this.name = name;
		this.age = age;
		display();

	}

	public static void main(String[] args) {
		Student1 s = new Student1();

//		Student1 s1=new Student1(2);
//		s1.display();
//		Student1 s2=new Student1(3,23);
//		s2.display();

	}

	void display() {
		System.out.println("STUDENT ID: " + id);
		System.out.println("STUDENT NAME: " + name);
		System.out.println("STUDENT AGE: " + age);
	}

}
