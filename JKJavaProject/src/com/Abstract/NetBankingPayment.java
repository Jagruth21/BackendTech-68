package com.Abstract;

public class NetBankingPayment implements Payment{

	    double lastAmount;

	    @Override
	    public double pay(double amount) {
	        validatepayment();
	        lastAmount = amount;
	        System.out.println("🏦 Redirecting to Bank Gateway...");
	        System.out.println("🏦 NetBanking Payment Completed.");
	        return lastAmount;
	    }

	    @Override
	    public double refund(double amount) {
	        System.out.println("🏦 Refund sent via NetBanking (24 hrs).");
	        return amount;
	    }

	    @Override
	    public String generatereceipt() {
	        return "Receipt -> Method: NetBanking | Amount: " + lastAmount + " | Status: SUCCESS";
	    }
	

}
