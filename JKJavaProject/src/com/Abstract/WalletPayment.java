package com.Abstract;

public class WalletPayment implements Payment {

	    double walletBalance = 2000;
	    double lastAmount;

	    @Override
	    public double pay(double amount) {
	        validatepayment();
	        if(walletBalance >= amount) {
	            walletBalance -= amount;
	            lastAmount = amount;
	            System.out.println("👛 Wallet Payment Done. Remaining Balance: " + walletBalance);
	            return walletBalance;
	        } else {
	            System.out.println("❌ Insufficient Wallet Balance");
	            return walletBalance;
	        }
	    }

	    @Override
	    public double refund(double amount) {
	        walletBalance += amount;
	        System.out.println("👛 Amount refunded to Wallet. Balance: " + walletBalance);
	        return walletBalance;
	    }

	    @Override
	    public String generatereceipt() {
	        return "Receipt -> Method: Wallet | Amount: " + lastAmount + " | Status: SUCCESS";
	    }
	
}
