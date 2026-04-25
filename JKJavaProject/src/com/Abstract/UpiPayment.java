package com.Abstract;

public class UpiPayment implements Payment {


	    double lastAmount;

	    @Override
	    public double pay(double amount) {
	        validatepayment();
	        lastAmount = amount;
	        System.out.println("📱 UPI Payment Successful.");
	        return lastAmount;
	    }

	    @Override
	    public double refund(double amount) {
	        System.out.println("📱 Instant UPI Refund Completed.");
	        return amount;
	    }

	    @Override
	    public String generatereceipt() {
	        return "Receipt -> Method: UPI | Amount: " + lastAmount + " | Status: SUCCESS";
	    }

}
