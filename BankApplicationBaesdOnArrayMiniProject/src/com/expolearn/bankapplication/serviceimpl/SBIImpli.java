package com.expolearn.bankapplication.serviceimpl;

import java.util.Scanner;

import com.expolearn.bankapplication.Validation.Validation;
import com.expolearn.bankapplication.model.Account;
import com.expolearn.bankapplication.model.Constant;
import com.expolearn.bankapplication.service.RBI;

public class SBIImpli implements RBI {

	boolean isAccountCreated = false;

	int accountCount = 0;

	Scanner sc = new Scanner(System.in);

	Account[] account = new Account[Constant.maxSize];

	@Override
	public void createAccount() {

		System.out.println("Enter Number You Need To Create Account :");

		int n = sc.nextInt();
		sc.nextLine();

		if (n <= 0) {
			System.out.println("Please Enter Valid Number");
			return;
		}

		if (accountCount + n > Constant.maxSize) {
			System.out.println("You Can Create Only " + (Constant.maxSize - accountCount) + " More Account(s)");
			return;
		}

		for (int i = 0; i < n; i++) {

			Account ac = new Account();

			long accountNo = Validation.getAccountNumber();
			ac.setAccountNumber(accountNo);

			String name = Validation.name();
			ac.setName(name);

			String adharNumber = Validation.adharcardNumber();
			ac.setAddharcardNumber(adharNumber);

			String pancardNumber = Validation.pancardNumber();
			ac.setPancard(pancardNumber);

			long contactNumber = Validation.getcontactNumber();
			ac.setContactNumber(contactNumber);

			String email = Validation.email();
			ac.setEmail(email);

			double accountBalance = Validation.accountBalance();
			ac.setAccountBalance(accountBalance);

			account[accountCount] = ac;

			accountCount++;

			System.out.println();
			System.out.println("Your Account Number is : " + accountNo);
			System.out.println("Account Created Successfully......!!!");
			System.out.println();

			isAccountCreated = true;
		}
	}

	@Override
	public void showAccountDeatils() {

		if (!isAccountCreated) {

			System.out.println("You need to create account first");
			return;
		}

		boolean flag = true;

		while (flag) {

			System.out.println();
			System.out.println("--------------------------");
			System.out.println("   BANK APPLICATION DATA  ");
			System.out.println("--------------------------");
			System.out.println();

			System.out.println("Enter Your Account Number :");

			long accountNumber = sc.nextLong();

			boolean acfound = false;

			for (int i = 0; i < accountCount; i++) {

				Account ac = account[i];

				if (ac != null && accountNumber == ac.getAccountNumber()) {

					System.out.println();
					{
						System.out.println(
								"|------------|--------------|------------------|-----------|---------------|---------------|----------------|");
						System.out.println(
								"|  Account No|    Name      | Adharcard Number |  PanCard  | Contact Number|    Email      | Account Balance|");
						System.out.println(
								"|------------|--------------|------------------|-----------|---------------|---------------|----------------|");
						System.out.println("|" + ac.getAccountNumber() + " " + "|" + ac.getName() + " " + "|"
								+ ac.getAddharcardNumber() + "      " + "|" + ac.getPancard() + "  " + "|"
								+ ac.getContactNumber() + "     " + "|" + ac.getEmail() + "" + "|"
								+ ac.getAccountBalance() + "         " + "|");
						System.out.println(
								"|------------|--------------|------------------|-----------|---------------|---------------|----------------|");
					}

					acfound = true;

					break;
				}
			}

			if (!acfound) {

				System.out.println("Invalid Account Number");
			}

			System.out.println();
			System.out.println("Do You Want To See Another Account Details ?");
			System.out.println("|----------------------------|");
			System.out.println("|1. Yes                      |");
			System.out.println("|----------------------------|");
			System.out.println("|2. No                       |");
			System.out.println("|----------------------------|");
			System.out.println("|3. Exit                     |");
			System.out.println("|----------------------------|");

			System.out.println("Enter Your Choice :");

			int choice = sc.nextInt();

			if (choice == 1) {

				flag = true;

			} else if (choice == 2 || choice == 3) {

				flag = false;

			} else {

				System.out.println("Invalid Choice");
				System.out.println("Returning To Main Menu...");
				flag = false;
			}
		}
	}

	@Override
	public void showAccountBalance() {

		if (isAccountCreated) {

			System.out.println("Enter Your Account Number :");

			long enterAccountNumber = sc.nextLong();

			boolean acfound = false;

			for (int i = 0; i < accountCount; i++) {

				Account ac = account[i];

				if (ac != null && enterAccountNumber == ac.getAccountNumber()) {

					System.out.println("Account Number : " + ac.getAccountNumber());

					System.out.println("Account Holder Name : " + ac.getName());

					System.out.println("Account Balance : " + ac.getAccountBalance());

					acfound = true;

					break;
				}
			}

			if (!acfound) {

				System.out.println("Invalid Account Number");
			}

		} else {

			System.out.println("You need to create account first");
		}
	}

	@Override
	public void depositMoney() {

		if (isAccountCreated) {

			System.out.println("Enter Your Account Number :");

			long enterAccountNumber = sc.nextLong();

			boolean acfound = false;

			for (int i = 0; i < accountCount; i++) {

				Account ac = account[i];

				if (ac != null && enterAccountNumber == ac.getAccountNumber()) {

					System.out.println("Enter Amount To Deposit :");

					double amount = sc.nextDouble();

					if (amount > 0) {

						double newBalance = ac.getAccountBalance() + amount;

						ac.setAccountBalance(newBalance);

						System.out.println("Amount Deposited Successfully");

						System.out.println("Updated Balance : " + newBalance);

					} else {

						System.out.println("Invalid Deposit Amount");
					}

					acfound = true;

					break;
				}
			}

			if (!acfound) {

				System.out.println("Invalid Account Number");
			}

		} else {

			System.out.println("You need to create account first");
		}
	}

	@Override
	public void withdrawMoney() {

		if (isAccountCreated) {

			System.out.println("Enter Your Account Number :");

			long enterAccountNumber = sc.nextLong();

			boolean acfound = false;

			for (int i = 0; i < accountCount; i++) {

				Account ac = account[i];

				if (ac != null && enterAccountNumber == ac.getAccountNumber()) {

					System.out.println("Enter Amount To Withdraw :");

					double amount = sc.nextDouble();

					if (amount > 0 && amount <= ac.getAccountBalance()) {

						double newBalance = ac.getAccountBalance() - amount;

						ac.setAccountBalance(newBalance);

						System.out.println("Amount Withdraw Successfully");

						System.out.println("Remaining Balance : " + newBalance);

					} else {

						System.out.println("Insufficient Balance or Invalid Amount");
					}

					acfound = true;

					break;
				}
			}

			if (!acfound) {

				System.out.println("Invalid Account Number");
			}

		} else {

			System.out.println("You need to create account first");
		}
	}

	@Override
	public void updateAccountDetails() {

		if (isAccountCreated) {

			System.out.println("Enter Your Account Number :");

			long enterAccountNumber = sc.nextLong();

			boolean acfound = false;

			for (int i = 0; i < accountCount; i++) {

				Account ac = account[i];

				if (ac != null && enterAccountNumber == ac.getAccountNumber()) {

					acfound = true;

					boolean flag = true;

					while (flag) {

						System.out.println();
						System.out.println("=====Do You Want To Change Any Menu==========");
						System.out.println("|===========================================|");
						System.out.println("|            1. Change Name                 |");
						System.out.println("|===========================================|");
						System.out.println("|            2. Change Contact Number       |");
						System.out.println("|===========================================|");
						System.out.println("|            3. Change Email Id             |");
						System.out.println("|===========================================|");
						System.out.println("|            4. Exit                        |");
						System.out.println("|===========================================|");

						System.out.println("Enter Your Choice Between 1 to 4 :");

						int ch = sc.nextInt();

						switch (ch) {

						case 1:

							System.out.println("Enter Your Change Name :");

							String name = sc.next();

							ac.setName(name);

							System.out.println("Name Updated Successfully");

							break;

						case 2:

							System.out.println("Enter Your Change Contact Number :");

							long contactNumber = sc.nextLong();

							ac.setContactNumber(contactNumber);

							System.out.println("Contact Number Updated Successfully");

							break;

						case 3:

							System.out.println("Enter Your Change Email Address :");

							String email = sc.next();

							ac.setEmail(email);

							System.out.println("Email Updated Successfully");

							break;

						case 4:

							flag = false;

							System.out.println("Returning To Main Menu...");

							break;

						default:

							System.out.println("Your Choice is Wrong. Please Enter Choice Between 1 to 4");

							break;
						}
					}

					break;
				}
			}

			if (!acfound) {

				System.out.println("Invalid Account Number");
			}

		} else {

			System.out.println("You need to create account first");
		}
	}
}