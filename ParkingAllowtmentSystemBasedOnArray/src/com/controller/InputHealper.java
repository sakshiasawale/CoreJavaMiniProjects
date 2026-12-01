package com.controller;

import java.io.IOException;
import java.util.Scanner;

import com.fileoperation.FileOpreration;
import com.model.Vehicle;
import com.service.Parking;

public class InputHealper {

    public static void main(String[] args) throws IOException {

        System.out.println("****************************************");
        System.out.println("|      WELCOME Parking System           |");
        System.out.println("****************************************");
        System.out.println();

        Scanner sc = new Scanner(System.in);

        boolean flag = true;

        Parking parking = new Parking();

        Vehicle vehicle = new Vehicle();

        while (flag) {

            System.out.println("------------------------------");
            System.out.println("|   ALL Parking APPLICATION  |");
            System.out.println("------------------------------");

            System.out.println("|----------------------------|");
            System.out.println("|1. Add Vehicle              |");
            System.out.println("|----------------------------|");
            System.out.println("|2. Display All Vehicle      |");
            System.out.println("|----------------------------|");
            System.out.println("|3. Search Vehicle By Number |");
            System.out.println("|----------------------------|");
            System.out.println("|4. Count Vehicle By Types   |");
            System.out.println("|----------------------------|");
            System.out.println("|5. Get All Vehicles         |");
            System.out.println("|----------------------------|");
            System.out.println("|6. File Information         |");
            System.out.println("|----------------------------|");
            System.out.println("|7. File Backup              |");
            System.out.println("|----------------------------|");
            System.out.println("|8. Delete File              |");
            System.out.println("|----------------------------|");
            System.out.println("|9. Exit                     |");
            System.out.println("|----------------------------|");

            System.out.println();
            System.out.println("---- Enter Your Choice Between 1 to 10 ----");

            int ch = sc.nextInt();

            switch (ch) {

            case 1:

                parking.addVehicle();

                break;

            case 2:

                parking.displayVehicles();

                break;

            case 3:

                parking.searchVehicles();

                break;

            case 4:

                parking.countVehiclesByType();

                break;


            case 5:

                FileOpreration.getAllVehicles();

                break;

            case 6:

                FileOpreration.fileInformation();

                break;

            case 7:

                FileOpreration.backupFile();

                break;

            case 8:

                FileOpreration.deleteFile();

                break;

            case 9:

                flag = false;

                break;

            default:

                System.out.println(
                    "Invalid Choice. Please enter choice between 1 to 10."
                );

                break;
            }
        }

        System.out.println("Thank you, visit again!!!!!");

        sc.close();
    }
}