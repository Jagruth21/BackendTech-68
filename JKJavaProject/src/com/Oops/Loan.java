package com.Oops;

public interface Loan {
	public abstract String getPhoneNum();

	public abstract boolean validatePhone(String phone);

	public abstract String getAadharNum();

	public abstract boolean validateAadharNum(String aadhar);

	public abstract String getPanNum();

	public abstract boolean validatePanNum(String pan);

	public abstract String getUserName();

	public abstract int getUserAge();

	public abstract double getUserSalary();

	public abstract int getCreditScore();

	public abstract double getROI();

	public abstract String getAddressDetails();
}
