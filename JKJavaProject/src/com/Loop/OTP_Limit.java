package com.Loop;

import java.util.Random;
import java.util.Scanner;

public class OTP_Limit {

	public static void main(String[] args) {

		Random r = new Random();
		int otp = 100000 + r.nextInt(900000); // 6-digit OTP
		System.out.println("Generated OTP: " + otp);
		Scanner sc = new Scanner(System.in);
		int attempts = 3;
		long lockTime = 0; // store lock time-stamp

		while (true) {
			if (lockTime != 0) {
				long currentTime = System.currentTimeMillis();
				long diff = currentTime - lockTime;
				if (diff < 86400000) {	// 24 hours = 86400000ms
					System.out.println("Limit reached! Please wait 24 hours to generate new OTP.");
					break;
				} else {
					attempts = 3;
					lockTime = 0;
					System.out.println("You can try again now.");
				}
			}
			System.out.print("Enter OTP: ");
			int userOtp = sc.nextInt();
			if (userOtp == otp) {
				System.out.println("OTP Verified Successfully!");
				break;
			} else {
				attempts--;
				if (attempts > 0) {
					System.out.println("Wrong OTP! Attempts left: " + attempts);
				} else {
					System.out.println("You entered wrong OTP 3 times!");
					System.out.println("Account locked for 24 hours.");
					lockTime = System.currentTimeMillis();
				}
			}
		}

		sc.close();
	}
}