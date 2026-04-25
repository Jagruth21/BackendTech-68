package com.Application;

public class Account_Details {
	private long accountno;
	private String name;
	private int pin;
	private double balance;
	
	public void setAccountNo(long accountno) {
		this.accountno=accountno;
	}
	public void setName(String name) {
		this.name=name;
	}
	public void setPin(int pin) {
		this.pin=pin;
	}
	public void setBalance(double balance) {
		this.balance=balance;
	}
	
	public long getAccountNo() {
		return accountno;
	}
	public String getName() {
		return name;
	}
	public int getPin() {
		return pin;
	}
	public double getBalance() {
		return balance;
	}
}
