package com.javaintro;
import java.util.Scanner;

// Area of Square=side*side
//Area of Rectangle=length*Breadth

public class TestMethods1{
	
	void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Square Side:");
		double d=sc.nextDouble();
		System.out.println("Area of Square: "+ArofSquare(d));
		
		System.out.println("Enter a Rectangle Length: ");
		double d1=sc.nextDouble();
		System.out.println("Enter a Rectangle Breadth: ");
		double d2=sc.nextDouble();
		System.out.println("Area of Rectangle: "+ArofRectangle(d1,d2));
		
		System.out.println("Enter a Circle Radius:");
		double d3=sc.nextDouble();
		System.out.println("Area of Circle: "+ArofSquare(d3));
		
		System.out.println("Enter a Trinagle Base: ");
		double d4=sc.nextDouble();
		System.out.println("Enter a Trinagle Height: ");
		double d5=sc.nextDouble();
		System.out.println("Area of Traingle: "+ArofRectangle(d4,d5));
		sc.close();
	}
	double ArofSquare(double side){
		double arofsq = side*side;
		return arofsq;
		
	}
	
	double ArofRectangle(double length,double breadth) {
		double arofrec=length*breadth;
		return arofrec;
	}
	double ArofCircle(double radius) {
		return Math.PI*radius*radius;
	}
	double ArofTriangle(double base,double height) {
		return 0.5*base*height;
	}
	
}
