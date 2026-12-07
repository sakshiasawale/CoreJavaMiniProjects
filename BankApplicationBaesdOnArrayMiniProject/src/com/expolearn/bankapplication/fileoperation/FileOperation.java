package com.expolearn.bankapplication.fileoperation;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import com.expolearn.bankapplication.model.Account;
import com.expolearn.bankapplication.model.Constant;

public class FileOperation {

	public static void saveAccountDetails(Account[] accounts) {

        try (FileOutputStream fos =new FileOutputStream("account.txt");

             ObjectOutputStream oos =new ObjectOutputStream(fos)) {

            oos.writeObject(accounts);

            System.out.println("Account Details Saved Successfully!");

        } catch (IOException e) {

            System.out.println("Error While Saving Account Details!");
            e.printStackTrace();
        }
    }

    // Deserialization
    public static Account[] readAccountDetails() {

    	Account[] accounts=new Account[Constant.maxSize];
        File file = new File("account.txt");

        if (!file.exists()) {

            System.out.println("Account file not found.");
            return accounts;
        }
        
        try (FileInputStream fis = new FileInputStream(file);
             ObjectInputStream ois = new ObjectInputStream(fis)) {

        	accounts=(Account [])ois.readObject();
               //accounts = (Account[]) ois.readObject();

               System.out.println("Account details loaded successfully.");

           } catch (IOException | ClassNotFoundException e) {

               System.out.println("Error while reading account details.");
               e.printStackTrace();
           }
		return accounts;

           
       }
}
