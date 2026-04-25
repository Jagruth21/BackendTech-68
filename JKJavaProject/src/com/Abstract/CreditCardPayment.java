package com.Abstract;

public class CreditCardPayment implements Payment {

	    double lastAmount;

	    @Override
	    public double pay(double amount) {
	        validatepayment();
	        double charge = amount * 0.02; // 2% charge
	        lastAmount = amount + charge;
	        System.out.println("💳 Credit Card Payment Processed. Charge applied: " + charge);
	        return lastAmount;
	    }

	    @Override
	    public double refund(double amount) {
	        System.out.println("💳 Refund initiated to Credit Card (3 working days)");
	        return amount - (amount * 0.01);
	    }

	    @Override
	    public String generatereceipt() {
	        return "Receipt -> Method: CreditCard | Amount: " + lastAmount + " | Status: SUCCESS";
	    }

	    // Overriding default method
	    @Override
	    public void validatepayment() {
	        System.out.println("🔐 Credit Card Validation + OTP Verification...");
	    }

		
	

}
