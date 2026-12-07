
package com.usermanagement.controller;

import java.util.Scanner;

import com.usermanagement.service.UserService;
import com.usermanagement.service.UserServiceImpl;

public class UserController {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

	
		UserService service = (UserService) new UserServiceImpl();

		int choice = 0;

		do {

			System.out.println("===============================================");
			System.out.println("\n============ USER MANAGEMENT SYSTEM ===========");
			System.out.println("|=============================================|");
			System.out.println("|             1. Create User                  |");
			System.out.println("|=============================================|");
			System.out.println("|            2. Display User                  |");
			System.out.println("|=============================================|");
			System.out.println("|             3. Update User                  |");
			System.out.println("|=============================================|");
			System.out.println("|             4. Delete User                  |");
			System.out.println("|=============================================|");
			System.out.println("|             5. Exit                         |");
			System.out.println("===============================================");

			System.out.print("Enter your choice: ");

			try {
				choice = Integer.parseInt(sc.nextLine());

			} catch (NumberFormatException e) {

				System.out.println("Invalid input. Enter a number.");
				continue;
			}

			switch (choice) {

			case 1:
				service.createUser();
				break;

			case 2:
				service.displayUserInfo();
				break;

			case 3:
				service.updateUserInfo();
				break;

			case 4:
				service.deleteUserInfo();
				break;

			case 5:
				System.out.println("Thank you for using User Management System.");
				break;

			default:
				System.out.println("Invalid choice. Please select 1 to 5.");
			}

		} while (choice != 5);

		sc.close();
	}
}
