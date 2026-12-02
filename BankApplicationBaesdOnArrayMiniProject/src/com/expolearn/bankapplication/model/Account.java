package com.expolearn.bankapplication.model;

public class Account {

	private long accountNumber;
	private String name;
	private String addharcardNumber;
	private String pancard;
	private long contactNumber;
	private String email;
	private double accountBalance;

	public long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddharcardNumber() {
		return addharcardNumber;
	}

	public void setAddharcardNumber(String addharcardNumber) {
		this.addharcardNumber = addharcardNumber;
	}

	public String getPancard() {
		return pancard;
	}

	public void setPancard(String pancard) {
		this.pancard = pancard;
	}

	public long getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(long contactNumber) {
		this.contactNumber = contactNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public double getAccountBalance() {
		return accountBalance;
	}

	public void setAccountBalance(double accountBalance) {
		this.accountBalance = accountBalance;
	}

	@Override
	public String toString() {
		return "Account Details\n"
				+ "Account Number : " + accountNumber + "\n"
				+ "Name : " + name + "\n"
				+ "Aadhaar Card Number : " + addharcardNumber + "\n"
				+ "PAN Card Number : " + pancard + "\n"
				+ "Contact Number : " + contactNumber + "\n"
				+ "Email : " + email + "\n"
				+ "Account Balance : " + accountBalance;
	}
}