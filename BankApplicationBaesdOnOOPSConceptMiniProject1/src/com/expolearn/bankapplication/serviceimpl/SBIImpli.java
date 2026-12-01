package com.expolearn.bankapplication.serviceimpl;

import java.util.Scanner;

import com.expolearn.bankapplication.Validation.Validation;
import com.expolearn.bankapplication.model.Account;
import com.expolearn.bankapplication.service.RBI;

public class SBIImpli implements RBI {

	boolean isAccountCreated = false;
	
	Scanner sc = new Scanner(System.in);
	Account ac = new Account();
	
	@Override
	public void createAccount() {

		long accounNumber =Validation.getAccountNumber();
		ac.setAccountNumber(accounNumber);
		
		
//		System.out.println("Enter your Name:");
		String name =Validation.name();
		ac.setName(name);
		
//		System.out.println("Enter Your Adharcard Number:");
		String adharcardNumber =Validation.adharcardNumber();
		ac.setAddharcardNumber(adharcardNumber);
		
//		System.out.println("Enter your Pancard Number:");
		String pancardNumber =Validation.pancardNumber();
		ac.setPancard(pancardNumber);
		
//		System.out.println("Enter your Contact Number:");
//		ac.setContactNumber(sc.nextLong());
//		
//		System.out.println("Enter Your Email :");
		String email = Validation.email();
		ac.setEmail(email);
		
		long contactNumber = Validation.getcontactNumber();
		ac.setContactNumber(contactNumber);
		
		System.out.println("Enter your Account Balance:");
		ac.setAccountBalance(sc.nextDouble());
		
		System.out.println("Your Account Number is : "+ accounNumber);
		
		
		
		isAccountCreated = true;
		
	    System.out.println("Account Create Successfully......!!!");
	    System.out.println();
	}

	@Override
	public void showAccountDeatils() {
		System.out.println("--------------------------");
		System.out.println("   BANK APPLICATION DATA  ");
		System.out.println("--------------------------");
		System.out.println();
		
		System.out.println("Enter Your Account Number:");
		long accountNumber = sc.nextLong();
		if(accountNumber == ac.getAccountNumber())
		{
			System.out.println("|------------|--------------|------------------|-----------|---------------|---------------|----------------|");
			System.out.println("|  Account No|    Name      | Adharcard Number |  PanCard  | Contact Number|    Email      | Account Balance|");
			System.out.println("|------------|--------------|------------------|-----------|---------------|---------------|----------------|");
			System.out.println("|"+ac.getAccountNumber()+" "+"|"+ac.getName()+" "+"|"+ac.getAddharcardNumber()+"      "+"|"+ac.getPancard()+"  "+"|"+ac.getContactNumber()+"     "+"|"+ac.getEmail()+""+"|"+ac.getAccountBalance()+"         "+"|");
			System.out.println("|------------|--------------|------------------|-----------|---------------|---------------|----------------|");
		}
		else
		{
			System.out.println("Account Doesn't Exit !!!!!");
		}
	}

	@Override
	public void showAccountBalance() {
		System.out.println("Enter Your Account Number :");
		long accountNumber = sc.nextLong();
		if(accountNumber == ac.getAccountNumber())
		{
			System.out.println("Current Account Balance :"+ac.getAccountBalance());
		}
		else
		{
			System.out.println("Account Doesn't Exit !!!!!");
		}
	}

	@Override
	public void depositMoney() {
		
		if(isAccountCreated) {
		System.out.println("Enter Amount You Want to Deposit : ");
		 double depositMoney = sc.nextDouble();
		double updatedBalance = ac.getAccountBalance() + depositMoney;
		ac.setAccountBalance(updatedBalance);	
		System.out.println("Deposite Amount:"+depositMoney);
		System.out.println("Updated Amount:"+updatedBalance);
		
		}else {
			System.out.println("you need to create account...!");
			createAccount();
		}
	}

	@Override
	public void withdrawMoney() {
		if(isAccountCreated) {
		System.out.println("Enter Amount You Want to Withdreaw : ");
		double withdrawMoney = sc.nextDouble();
		double updatedBalance = ac.getAccountBalance() - withdrawMoney;
		ac.setAccountBalance(updatedBalance);	
		System.out.println("Withdraw Amount:"+withdrawMoney);
		System.out.println("Updated Amount:"+updatedBalance);
		}else {
			System.out.println("you need to create account...!");
			createAccount();
		}
	}

	@Override
	public void updateAccountDetails() {
		
		boolean flag=true;
		while(flag)
		{
			System.out.println("|===========================================|");
			System.out.println("|            1. Change Name                 |");
			System.out.println("|===========================================|");
			System.out.println("|            2. Change Contact Number       |");
			System.out.println("|===========================================|");
			System.out.println("|            3. Change Email Id             |");
			System.out.println("|===========================================|");
			System.out.println("|            4. Exit                        |");
			System.out.println("|===========================================|");
			
		System.out.println("Enter your Choice between 1 to 3 :");
		int ch = sc.nextInt();
		
		switch(ch)
		{
		case 1:
			System.out.println("Enter Your Change Name :");
			ac.setName(sc.next());
			break;
			
		case 2:
			System.out.println("Enter Your Change Contact Number :");
			ac.setContactNumber(sc.nextLong());
			break;
			
		case 3:
			System.out.println("Enter Your Change Email Address :");
			ac.setEmail((sc.next()));
			break;
			
		case 4:
			flag =  false;
			break;
			
		default:
			System.out.println("Your Choice is Wrong Please Correct Your Choice From 1 to 2");
			break;
		}
		}
	}

}
