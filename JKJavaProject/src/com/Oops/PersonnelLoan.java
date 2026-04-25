package com.Oops;

public class PersonnelLoan extends LoanApprovals {
	
	@Override
	public double getROI() {
		return 9.7;
	}

	public static void main(String[] args) {
		
		Loan pl=new PersonnelLoan();
		
		System.out.println("==========================================");
		System.out.println("💼 PERSONNEL-LOAN ELIGIBILITY CHECK SYSTEM");
		System.out.println("==========================================");

		String name = pl.getUserName();
		int age = pl.getUserAge();
		double salary = pl.getUserSalary();
		int credit = pl.getCreditScore();

		String phone = pl.getPhoneNum();
		String aadhar = pl.getAadharNum();
		String pan = pl.getPanNum();

		System.out.println("\n🔍 Checking Eligibility...");
		System.out.println("------------------------------------");

		if (age>25 && salary >= 800000 && credit > 720  ) {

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
			System.out.println(pl.getAddressDetails());
			System.out.println("\n📈 Loan ROI: " + pl.getROI() + "%");

		} else {
			System.out.println("\n🚫 SORRY! You Are Not Eligible For Loan");
			System.out.print(" Better Luck Next Time");
		}

		System.out.println("\n====================================");	
	}
}
