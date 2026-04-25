package com.Oops;

public class HomeLoan extends LoanApprovals {
	
	@Override 
	public double getROI() {
		return 8.0;
	}

	public static void main(String[] args) {
		Loan hl = new HomeLoan();

		System.out.println("====================================");
		System.out.println("🏦 HOME-LOAN ELIGIBILITY CHECK SYSTEM");
		System.out.println("====================================");

		String name = hl.getUserName();
		int age = hl.getUserAge();
		double salary = hl.getUserSalary();
		int credit = hl.getCreditScore();

		String phone = hl.getPhoneNum();
		String aadhar = hl.getAadharNum();
		String pan = hl.getPanNum();

		System.out.println("\n🔍 Checking Eligibility...");
		System.out.println("------------------------------------");

		if (age>25 && salary >= 600000 && credit > 700 ) {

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
			System.out.println(hl.getAddressDetails());
			System.out.println("\n📈 Loan ROI: " + hl.getROI() + "%");

		} else {
			System.out.println("\n🚫 SORRY! You Are Not Eligible For Loan");
			System.out.print(" Better Luck Next Time");
		}

		System.out.println("====================================");
	}

}
