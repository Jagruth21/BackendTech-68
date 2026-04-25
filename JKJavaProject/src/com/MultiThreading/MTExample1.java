package com.MultiThreading;

public class MTExample1 extends Thread {

	public static void main(String[] args) {
		
		Thread current = Thread.currentThread();
		System.out.println("Current Thread: " + current.getName());
		System.out.println(Thread.currentThread());
		System.out.println("-------------------------------");
		
		MTExample1 e1= new MTExample1();
		e1.start();
	}
	public void run() {
		
		System.out.println("Hello Thread 1");
		System.out.println("-------------------------------");
		for(int i=1;i<=30;i++) {
			System.out.print(i+" ");
		}
	}
	
}
