package com.MultiThreading;

class TThread extends Thread{
	int n;

	TThread(int n){
		this.n=n;
	}
	
	public void run() {
		for(int i=0;i<=10;i++) {
			System.out.println(n+"*"+i+"="+(n*i));
		}
	}
}
public class MTExample2 {
	
	public static void main(String[] args) {
		TThread t=new TThread(17);
		TThread t1=new TThread(21);
		TThread t2=new TThread(31);
		
		t.start();
		t1.start();
		t2.start();
		
	}
}
