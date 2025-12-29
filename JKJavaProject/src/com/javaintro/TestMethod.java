package com.javaintro;

public class TestMethod {
	static void hello1(int a,int b) {
		int c=a+b;
		System.out.println("CALLING HELLO1 METHOD = "+c);//'c' value->assign to next method	
		hello2(c,40);
	}
	
	static void hello2(int c,int d) {
		int e=d-c;
		System.out.println("CALLING HELLO2 METHOD = "+e);//'e' value->assign to next method
		hello3(e,50);
	}
	static void hello3(int e,int f) {
		int h=f/e;
		System.out.println("CALLING HELLO3 METHOD = "+h);//'h' value->assign to next method
		hello4(h,60);
		return;
	}
	static void hello4(int h,int i) {
		int k=i*h;
		System.out.println("CALLING HELLO4 METHOD = "+k);//'k' value->assign to next method
	}
	
	
	public static void main(String[] args) {
		System.out.println("************CALLING STATIC METHOD***************");
		hello1(10,20);
		TestMethod L=new TestMethod();
		System.out.println("************CALLING INSTANCE METHOD***************");
		L.World1(10,20);
		
	}
	
	void World1(int A,int B) {
		int C=A+B;
		System.out.println("CALLING WORLD1 METHOD = "+C);//'C' value->assign to next method	
		World2(C,40);
	}
	
	void World2(int C,int D) {
		int E=D-C;
		System.out.println("CALLING WORLD2 METHOD = "+E);//'E' value->assign to next method
		World3(E,50);
	}
	void World3(int E,int F) {
		int H=F/E;
		System.out.println("CALLING WORLD3 METHOD = "+H);//'H' value->assign to next method
		World4(H,60);
		return;
	}
	void World4(int H,int I) {
		int K=I*H;
		System.out.println("CALLING WORLD4 METHOD = "+K);//'K' value->assign to next method
	}
}
