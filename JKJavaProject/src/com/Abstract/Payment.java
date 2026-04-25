package com.Abstract;

public interface Payment {

	// Abstract methods
	public double pay(double amount);

	public double refund(double amount);

	public String generatereceipt();

	// Default Method
	public default void validatepayment() {
		System.out.println("🔎 Validating basic payment details...");
	}

	// Static Method
	public static void paymentGuidelines() {
		System.out.println("📌 Payment Guidelines:");
		System.out.println("✔ Do not share OTP");
		System.out.println("✔ Use secure internet connection");
		System.out.println("✔ Refunds depend on payment mode");
	}

}
