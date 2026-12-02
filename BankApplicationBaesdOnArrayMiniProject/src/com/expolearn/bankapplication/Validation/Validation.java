package com.expolearn.bankapplication.Validation;

import java.util.Scanner;

public class Validation {

    static Scanner sc = new Scanner(System.in);

    public static long getAccountNumber() {

        long accountNumber = (long) (Math.random() * Math.pow(10, 11));

        return accountNumber;
    }

    public static String name() {

        while (true) {

            System.out.println("Enter Your Name :");

            String name = sc.nextLine().trim();

            String regex = "^[A-Za-z ]+$";

            if (!name.isEmpty() && name.matches(regex)) {

                return name;
            }

            System.out.println("Invalid Name. Please Try Again.");
        }
    }

    public static String adharcardNumber() {

        while (true) {

            System.out.println("Enter Your Aadhaar Card Number :");

            String adharNo = sc.nextLine().trim();

            String regex = "[2-9][0-9]{3} [0-9]{4} [0-9]{4}";

            if (adharNo.matches(regex)) {

                return adharNo;
            }

            System.out.println("Invalid Aadhaar Card Number. Please Try Again.");
        }
    }

    public static String pancardNumber() {

        while (true) {

            System.out.println("Enter Your PAN Card Number :");

            String panNo = sc.nextLine().trim().toUpperCase();

            String regex = "[A-Z]{5}[0-9]{4}[A-Z]";

            if (panNo.matches(regex)) {

                return panNo;
            }

            System.out.println("Invalid PAN Card Number. Please Try Again.");
        }
    }

    public static long getcontactNumber() {

        while (true) {

            System.out.println("Enter Your Contact Number :");

            String contact = sc.nextLine().trim();

            String regex = "[6-9][0-9]{9}";

            if (contact.matches(regex)) {

                return Long.parseLong(contact);
            }

            System.out.println("Invalid Contact Number. Please Try Again.");
        }
    }

    public static String email() {

        while (true) {

            System.out.println("Enter Your Email :");

            String email = sc.nextLine().trim();

            String regex = "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}";

            if (email.matches(regex)) {

                return email;
            }

            System.out.println("Invalid Email. Please Try Again.");
        }
    }

    public static double accountBalance() {

        while (true) {

            System.out.println("Enter Your Account Balance :");

            String balanceInput = sc.nextLine().trim();

            try {

                double balance = Double.parseDouble(balanceInput);

                if (balance > 500) {

                    System.out.println("Account Balance is : " + balance);

                    return balance;
                }

                System.out.println("Account Balance Should Be Greater Than 500.");

            } catch (NumberFormatException e) {

                System.out.println("Invalid Balance. Please Enter a Valid Number.");
            }
        }
    }
}