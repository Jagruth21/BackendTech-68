package com.javaintro;

public class Fields {

		public static  String COMPANYNAME="YULU";
		static int INSURENCE_FEE=500;
		static int AMOUNT=1500;
	static String welcome() {
	return COMPANYNAME;
	}
	
	static int getInsurence() {
		return INSURENCE_FEE;
	}
	static int DailyRate() {
		return AMOUNT;
	}
	static int BaseAmount(int days) {
		int DAYS=(days*AMOUNT);
		
		return DAYS;
	}
	static int TOTAL_AMOUNT() {
	
		return BaseAmount(12)+getInsurence();
	}
	public static void main(String[] args) {
	welcome();
	getInsurence();
	DailyRate();
	BaseAmount(12);
	System.out.println("BASE_AMOUNT: "+BaseAmount(12));
	TOTAL_AMOUNT();
	System.out.println("TOTAL_AMOUNT: "+TOTAL_AMOUNT());
	
	}

}
