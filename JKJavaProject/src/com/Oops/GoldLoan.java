package com.Oops;

public class GoldLoan extends LoanApprovals {
	
	@Override
	public double getROI() {
		return 6.0;
	}

	public static void main(String[] args) {

		Loan gl = new GoldLoan();

		System.out.println("====================================");
		System.out.println("💼 GOLD-LOAN ELIGIBILITY CHECK SYSTEM");
		System.out.println("====================================");

		String name = gl.getUserName();
		int age = gl.getUserAge();
		double salary = gl.getUserSalary();
		int credit = gl.getCreditScore();

		String phone = gl.getPhoneNum();
		String aadhar = gl.getAadharNum();
		String pan = gl.getPanNum();

		System.out.println("\n🔍 Checking Eligibility...");
		System.out.println("------------------------------------");

		if (age>25 && salary >= 800000 && credit > 730) {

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
			System.out.println(gl.getAddressDetails());
			System.out.println("\n📈 Loan ROI: " + gl.getROI() + "%");

		} else {
			System.out.println("\n🚫 SORRY! You Are Not Eligible For Loan");
			System.out.print(" Better Luck Next Time");
		}

		System.out.println("====================================");

	}
}
