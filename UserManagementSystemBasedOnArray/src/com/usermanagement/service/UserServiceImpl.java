
package com.usermanagement.service;

import java.util.Scanner;

import com.usermanagement.model.User;
import com.usermanagement.util.Constant;
import com.usermanagement.util.Validators;

public class UserServiceImpl implements UserService {

    Scanner sc = new Scanner(System.in);

    User[] users = new User[Constant.MAX_SIZE];

    int count = 0;


    public boolean isDuplicateUid(int uid) {

        for (int i = 0; i < count; i++) {

            if (users[i].getUid() == uid) {
                return true;
            }
        }

        return false;
    }


    public int findUserIndex(int uid) {

        for (int i = 0; i < count; i++) {

            if (users[i].getUid() == uid) {
                return i;
            }
        }

        return -1;
    }


    public String readName() {

        while (true) {

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            if (Validators.validateName(name)) {
                return name;
            }

            System.out.println("Invalid name. Enter letters only.");
        }
    }


    public String readAddress() {

        while (true) {

            System.out.print("Enter Address: ");
            String address = sc.nextLine();

            if (Validators.validateAddress(address)) {
                return address;
            }

            System.out.println("Address cannot be empty.");
        }
    }

 
    public String readMobile() {

        while (true) {

            System.out.print("Enter Mobile Number: ");
            String mobile = sc.nextLine();

            if (Validators.validateMobile(mobile)) {
                return mobile;
            }

            System.out.println("Invalid mobile number. Enter 10 digits.");
        }
    }


    public String readAadhaar() {

        while (true) {

            System.out.print("Enter Aadhaar Number: ");
            String aadhaar = sc.nextLine();

            if (Validators.validateAadhaar(aadhaar)) {
                return aadhaar;
            }

            System.out.println("Invalid Aadhaar. Enter 12 digits.");
        }
    }


    public String readPan() {

        while (true) {

            System.out.print("Enter PAN Number: ");
            String pan = sc.nextLine();

            if (Validators.validatePan(pan)) {
                return pan;
            }

            System.out.println("Invalid PAN. Example: ABCDE1234F");
        }
    }

    public String readEmail() {

        while (true) {

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            if (Validators.validateEmail(email)) {
                return email;
            }

            System.out.println("Invalid email. Try again.");
        }
    }


    @Override
    public void createUser() {

        if (count == Constant.MAX_SIZE) {

            System.out.println("Storage full, cannot add more users");
            return;
        }

        System.out.print("Enter UID: ");
        int uid;

        try {
            uid = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid UID. Enter numbers only.");
            return;
        }

        if (isDuplicateUid(uid)) {

            System.out.println("UID already exists.");
            return;
        }

        String name = readName();
        String address = readAddress();
        String mobile = readMobile();
        String aadhaar = readAadhaar();
        String pan = readPan();
        String email = readEmail();

        User u = new User(uid, name, address,
                mobile, aadhaar, pan, email);

        users[count] = u;

        count++;

        System.out.println("User created successfully!");
    }

 
    @Override
    public void displayUserInfo() {

        if (count == 0) {

            System.out.println("No users found.");
            return;
        }

        for (int i = 0; i < count; i++) {

            System.out.println("\nUser " + (i + 1));

            System.out.println(users[i]);
        }
    }

 


@Override
public void updateUserInfo() {

    if (count == 0) {
        System.out.println("No users found.");
        return;
    }

    // Enter UID
    System.out.print("Enter UID to update: ");

    int uid;

    try {
        uid = Integer.parseInt(sc.nextLine());

        if (uid <= 0) {
            System.out.println("Invalid UID. UID must be positive.");
            return;
        }

    } catch (NumberFormatException e) {
        System.out.println("Invalid UID. Enter numbers only.");
        return;
    }

    // Find user
    int index = findUserIndex(uid);

    if (index == -1) {
        System.out.println("User not found.");
        return;
    }

    User u = users[index];

    int choice = 0;

    do {

        System.out.println("============================================");
        System.out.println("|          UPDATE USER DETAILS             |");
        System.out.println("|==========================================|");
        System.out.println("|          1. Update Name                  |");
        System.out.println("|==========================================|");
        System.out.println("|          2. Update Address               |");
        System.out.println("|==========================================|");
        System.out.println("|          3. Update Mobile Number         |");
        System.out.println("|==========================================|");
        System.out.println("|          4. Update Email                 |");
        System.out.println("|==========================================|");
        System.out.println("|          5. Exit                         |");
        System.out.println("============================================");

        System.out.print("Enter your choice: ");

        try {
            choice = Integer.parseInt(sc.nextLine());

        } catch (NumberFormatException e) {
            System.out.println("Invalid choice. Enter a number.");
            continue;
        }

        switch (choice) {

            case 1:
                u.setUname(readName());
                System.out.println("Name updated successfully!");
                break;

            case 2:
                u.setAddress(readAddress());
                System.out.println("Address updated successfully!");
                break;

            case 3:
                u.setMobileno(readMobile());
                System.out.println("Mobile number updated successfully!");
                break;

            case 4:
                u.setEmail(readEmail());
                System.out.println("Email updated successfully!");
                break;

            case 5:
                System.out.println("Exiting update menu.");
                break;

            default:
                System.out.println("Invalid choice. Select 1 to 5.");
        }

    } while (choice != 5);

}

  
    @Override
    public void deleteUserInfo() {

        if (count == 0) {

            System.out.println("No users found.");
            return;
        }

        System.out.print("Enter UID to delete: ");

        int uid;

        try {
            uid = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid UID.");
            return;
        }

        int index = findUserIndex(uid);

        if (index == -1) {

            System.out.println("User not found.");
            return;
        }

 
        for (int i = index; i < count - 1; i++) {

            users[i] = users[i + 1];
        }

        users[count - 1] = null;

        count--;

        System.out.println("User deleted successfully!");
    }
}
