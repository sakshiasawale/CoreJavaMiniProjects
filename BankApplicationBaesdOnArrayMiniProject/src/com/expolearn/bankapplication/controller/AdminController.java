package com.expolearn.bankapplication.controller;

import java.util.Scanner;

import com.expolearn.bankapplication.service.RBI;
import com.expolearn.bankapplication.serviceimpl.SBIImpli;

public class AdminController {

	public static void main(String[] args) {

		System.out.println("===========================================================");
		System.out.println("|*********************************************************|");
		System.out.println("|                WELCOME TO SBI BANK                      |");
		System.out.println("|*********************************************************|");
		System.out.println("===========================================================");

		Scanner sc = new Scanner(System.in);

		boolean flag = true;

		RBI rbi = new SBIImpli();

		while (flag) {

			System.out.println();
			System.out.println("===========================================================");
			System.out.println("|               ALL BANK APPLICATION Menu                 |");
			System.out.println("|---------------------------------------------------------|");
			System.out.println("|*********************************************************|");
			System.out.println("|---------------------------------------------------------|");
			System.out.println("|                  1. Create Account                      |");
			System.out.println("|---------------------------------------------------------|");
			System.out.println("|                  2. Show Account Deatils                |");
			System.out.println("|---------------------------------------------------------|");
			System.out.println("|                  3. Show Account Balance                |");
			System.out.println("|---------------------------------------------------------|");
			System.out.println("|                  4. Deposit Money                       |");
			System.out.println("|---------------------------------------------------------|");
			System.out.println("|                  5. Withdraw Money                      |");
			System.out.println("|---------------------------------------------------------|");
			System.out.println("|                  6. Update Account Details              |");
			System.out.println("|---------------------------------------------------------|");
			System.out.println("|                  7. Exit                                |");
			System.out.println("|---------------------------------------------------------|");
			System.out.println("|*********************************************************|");
			System.out.println("===========================================================");

			System.out.println();
			System.out.println("=========== Enter Your Choice Between 1 to 7 ==============");

			String input = sc.nextLine();

			try {

				int ch = Integer.parseInt(input);

				switch (ch) {

				case 1:
					rbi.createAccount();
					break;

				case 2:
					rbi.showAccountDeatils();
					break;

				case 3:
					rbi.showAccountBalance();
					break;

				case 4:
					rbi.depositMoney();
					break;

				case 5:
					rbi.withdrawMoney();
					break;

				case 6:
					rbi.updateAccountDetails();
					break;

				case 7:
					flag = false;
					break;

				default:
					System.out.println(
							"Your Choice is Wrong. Please Enter Choice Between 1 to 7."
					);
					break;
				}

			} catch (NumberFormatException e) {

				System.out.println(
						"Invalid Input. Please Enter Choice Between 1 to 7."
				);
			}
		}

		System.out.println("Thank you visit for again !!!!!");

		sc.close();
	}
}