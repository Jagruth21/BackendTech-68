package com.Oops;

import java.util.Scanner;

public class LoanApprovals implements Loan {
	Scanner sc = new Scanner(System.in);

	public String getPhoneNum() {
		String phone;
		do {
			System.out.println("📞 Enter Phone Number (10 Digits):");
			phone = sc.next();
		} while (!validatePhone(phone)); // repeat until valid
		return phone;
	}

	public boolean validatePhone(String phone) {
		if (phone.matches("^[6-9][0-9]{9}$")) {
			System.out.println("✅ Phone Number Verified");
			return true;
		} else {
			System.out.println("❌ Invalid Phone Number - Re Enter");
			return false;
		}
	}

	public String getAadharNum() {
		String aadhar;
		do {
			System.out.println("🆔 Enter Aadhar Number (12 Digits):");
			aadhar = sc.next();
		} while (!validateAadharNum(aadhar));
		return aadhar;
	}

	public boolean validateAadharNum(String aadhar) {
		if (aadhar.matches("^[2-9][0-9]{11}$")) {
			System.out.println("✅ Aadhar Verified");
			return true;
		} else {
			System.out.println("❌ Invalid Aadhar Number");
			return false;
		}
	}

	public String getPanNum() {
		String pan;
		do {
			System.out.println("💳 Enter PAN Number (ABCDE1234F):");
			pan = sc.next();
		} while (!validatePanNum(pan));
		return pan;
	}

	public boolean validatePanNum(String pan) {
		if (pan.matches("^[A-Z]{5}[0-9]{4}[A-Z]$")) {
			System.out.println("✅ PAN Verified");
			return true;
		} else {
			System.out.println("❌ Invalid PAN Number");
			return false;
		}
	}

	public String getUserName() {
		System.out.println("👤 Enter Your Name:");
		return sc.next();
	}

	public int getUserAge() {
		System.out.println("🎂 Enter Your Age:");
		int age = sc.nextInt();
		if (age <= 25) {
			System.out.println("⛔ Not Eligible | Age must be above 25");
			System.exit(0);
		}
		return age;
	}

	public double getUserSalary() {
		System.out.println("💰 Enter Your Annual Salary:");
		return sc.nextDouble();
	}

	public int getCreditScore() {
		System.out.println("📊 Enter Your Credit Score:");
		return sc.nextInt();
	}

	public double getROI() {
		return 8.7;
	}

	public String getAddressDetails() {
		System.out.println("\n🏠 Enter Address Details");
		System.out.println("----------------------------");

		sc.nextLine();
		System.out.print("📍 Plot Details: ");
		String plot = sc.nextLine();

		System.out.print("🏢 Apartment Name: ");
		String aptname = sc.nextLine();

		System.out.print("🛣 Street Name: ");
		String street = sc.nextLine();

		System.out.print("🌆 City: ");
		String city = sc.nextLine();

		System.out.print("📮 Pin Code: ");
		long pin = sc.nextLong();

		return "\n📌 Address Summary\n" + "------------------" + "\nPlot: " + plot + "\nApartment: " + aptname
				+ "\nStreet: " + street + "\nCity: " + city + "\nPinCode: " + pin;
	}

}
