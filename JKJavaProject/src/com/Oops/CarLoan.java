//package com.Oops;
//
//import java.util.Scanner;
//
//public class ConsoleApplication {
//	static Scanner sc = new Scanner(System.in);
//
//	boolean validatePhoneNum() {
//		System.out.println("Enter Phone Number ->Must be 10 Digits:");
//		String phone = sc.next();
//		if (phone.matches("^[6-9][0-9]{9}$")) {
//			return true;
//		} else {
//			System.out.println("Invalid Phone Number");
//			return false;
//		}
//	}
//
//	boolean validateAadharNum() {
//		System.out.println("Enter your Aadhar Number ->Must be 12 Digits:");
//		String aadhar = sc.next();
//		if (aadhar.matches("^[2-9][0-9]{11}$")) {
//			return true;
//		} else {
//			System.out.println("Invalid Aadhar Number");
//			return false;
//		}
//	}
//
//	boolean validatePanNum() {
//		System.out.println("Enter PAN Card Number ->Must be 5 Characters 4 Digits 1 Character:");
//		String pan = sc.next();
//		if (pan.matches("^[A-Z]{5}[0-9]{4}[A-Z]$")) {
//			return true;
//		} else {
//			System.out.println("Invalid PAN Card Number");
//			return false;
//		}
//	}
//
//	String getUserName() {
//		System.out.println("Enter Your Name:");
//		String name = sc.next();
//		return name;
//	}
//
//	int getUserAge() {
//		System.out.println("Enter Your Age: ");
//		int age = sc.nextInt();
//		if (age <= 25) {
//			System.out.println("Please check, you are not eligible");
//			System.exit(0);
//		}
//		return age;
//	}
//
//	double getUserSalary() {
//		System.out.println("Enter Your Salary: ");
//		double salary = sc.nextDouble();
//		return salary;
//	}
//
//	int getCreditScore() {
//		System.out.println("Enter Your Credit Score: ");
//		int credit = sc.nextInt();
//		return credit;
//	}
//
//	double getROI() {
//		double roi = 8.7;
//		return roi;
//	}
//
//	String getAddressDetails() {
//		String address = "";
//		System.out.println("Enter your Plot Details: ");
//		sc.nextLine();
//		String plot = sc.nextLine();
//
//		System.out.println("Enter your Apartment Name: ");
//		String aptname = sc.nextLine();
//
//		System.out.println("Enter your Street Name: ");
//		String street = sc.nextLine();
//
//		System.out.println("Enter your City: ");
//		String city = sc.nextLine();
//
//		System.out.println("Enter your PinCode: ");
//		long pin = sc.nextLong();
//
//		address = "\nPlot Details: " + plot + " " + "\nApartment Name: " + aptname + " " + "\nStreet Name: " + street
//				+ " " + "\nCity Name: " + city + " " + "\nPinCode: " + pin + " ";
//		return address;
//	}
//
//	public static void main(String[] args) {
//		
//		ConsoleApplication ca=new ConsoleApplication();
//		
//		String name = ca.getUserName();
//		int age = ca.getUserAge();
//		double salary = ca.getUserSalary();
//		int credit = ca.getCreditScore();
//		boolean phone= ca.validatePhoneNum();
//		boolean aadhar= ca.validateAadharNum();
//		boolean pan= ca.validatePanNum();
//	
//		if (age > 25 && salary >= 800000.00 && credit >= 750 && phone && aadhar
//				&& pan) {
//			System.out.println("Congratulations!! You Are Eligible To Get Loan: ");
//			System.out.println("Name: " + name + "\nAge: " + age + "\nSalary: " + salary + " \nCredit Score: " + credit
//					+ "\nPhone Num: " + phone + "\nAadhar Num: " +  aadhar+ "\nPanCard Num: "
//					+ pan);
//
//			System.out.println("Address Details: ");
//			String address = ca.getAddressDetails();
//			System.out.println("Address Details is: " + address);
//			System.out.println("Your Loan ROI is: " + ca.getROI());
//		} else {
//			System.out.println("You Are Not Eligible For Loan!! BetterLuck Next Time!!");
//		}
//	}
//}

package com.Oops;

public class CarLoan extends LoanApprovals {

	@Override
	public double getROI() {
		return 7.0;
	}

	public static void main(String[] args) {

		Loan cl = new CarLoan();

		System.out.println("====================================");
		System.out.println("🚗 CAR-LOAN ELIGIBILITY CHECK SYSTEM");
		System.out.println("====================================");

		String name = cl.getUserName();
		int age = cl.getUserAge();
		double salary = cl.getUserSalary();
		int credit = cl.getCreditScore();
		String phone = cl.getPhoneNum();
		String aadhar = cl.getAadharNum();
		String pan = cl.getPanNum();

		System.out.println("\n🔍 Checking Eligibility...");
		System.out.println("------------------------------------");

		if (age > 25 && salary >= 750000 && credit >= 750) {

			System.out.println("\n🎉🎉 CONGRATULATIONS 🎉🎉");
			System.out.println("✅ YOU ARE ELIGIBLE FOR LOAN");
			System.out.println("------------------------------------");
			System.out.println("👤 Name        : " + name);
			System.out.println("🎂 Age         : " + age);
			System.out.println("💰 Salary      : " + salary);
			System.out.println("📊 Credit Score: " + credit);
			System.out.println("📞 Phone Num   : " + phone);
			System.out.println("🆔 Aadhar Num  : " + aadhar);
			System.out.println("💳 PanCard Num : " + pan);
			System.out.println(cl.getAddressDetails());
			System.out.println("\n📈 Loan ROI: " + cl.getROI() + "%");

		} else {
			System.out.println("\n🚫 SORRY! You Are Not Eligible For Loan");
			System.out.print(" Better Luck Next Time");
		}

		System.out.println("\n====================================");
	}
}
