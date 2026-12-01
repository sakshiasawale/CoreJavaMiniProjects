package com.expolearn.bankapplication.Validation;

import java.util.Scanner;

public class Validation {
	 static Scanner sc = new Scanner(System.in);
	
	public static long getAccountNumber() {
		long accountNumber = (long) (Math.random() * Math.pow(10, 11));
		return accountNumber;
	}

	public static long getcontactNumber() {
		System.out.println("Enter Your Contact Number:");
		

		
		long number = sc.nextLong();

		if (number > 6000000000l && number < 9999999999l) {
			return number;
		} else {
			System.out.println("Invalid Contact Number");
		}
		return getcontactNumber();
		
		
	}
	
	public static String pancardNumber()
	{
		while(true)
		{
			System.out.println("Enter Your Pan Card Number :");
			String panNo = sc.next();
			String str = "[A-Z]{5}[0-9]{4}[A-Z]{1}";
			if(panNo.matches(str))
			{
				return panNo;
			}
			System.out.println("Inavlid PanCard Number Please Try Again ");
		}
	}

	public static String adharcardNumber()
	{
		while(true)
		{
//			sc.nextLine();
			System.out.println("Enter Your AdharCard Number :");
			String adharNo = sc.nextLine();
			String l = "[2-9]{1}[0-9]{3}[ ]{1}[0-9]{4}[ ]{1}[0-9]{4}";
			if(adharNo.matches(l))
			{
				return adharNo;
			}
			System.out.println("Inavlid AdharCard Number Please Try Again ");
		}
	}
	
	public static String name()
	{
		while(true)
		{
//			sc.nextLine();
			System.out.println("Enter Your Name :");
			
			String name = sc.nextLine();
			String fullName = "^[A-Za-z ]+$";
			if(name.matches(fullName))
			{
				return name;
			}
			System.out.println("Inavlid Name Please Try Again ");
		}
	}
	
	public static String email()
	{
	    while (true)
	    {
	    	sc.nextLine();
	        System.out.println("Enter Your Email :");
	        String email = sc.nextLine();
	        String regex = "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}";
	        if (email.matches(regex))
	        {
	            return email;
	        }
	        System.out.println("Invalid Email. Please Try Again");
	    }
	}
}
