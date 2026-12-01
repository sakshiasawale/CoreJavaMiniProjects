package com.validation;

import java.util.Scanner;

public class Validation {

    static Scanner sc = new Scanner(System.in);

 
    public static String vehicle_no() {

        while (true) {

            System.out.println("Enter Your Vehicle Number:");

            String vehicle_no = sc.next();

            String str = "[A-Z]{2}[0-9]{2}[A-Z]{2}[0-9]{4}";

            if (vehicle_no.matches(str)) {

                return vehicle_no;
            }

            System.out.println("Invalid Vehicle Number. Please Try Again");
        }
    }
    
    public static String owner_name()
	{
		while(true)
		{
			
			System.out.println("Enter Your Owner Name :");
			sc.nextLine();
			String name = sc.nextLine();
			String fullName = "^[A-Za-z ]+$";
			if(name.matches(fullName))
			{
				return name;
			}
			System.out.println("Inavlid Name Please Try Again ");
		}
	}
    
    public static String vehicle_type()
	{
		while(true)
		{
//			sc.nextLine();
			System.out.println("Enter Your Owner Name :");
			String vehicle_type = sc.nextLine();
			String vehicletype = "[A-Za-z ]+";
			if(vehicle_type.matches(vehicletype))
			{
				return vehicle_type;
			}
			System.out.println("Inavlid Vehicle Type Please Try Again ");
		}
	}
}

