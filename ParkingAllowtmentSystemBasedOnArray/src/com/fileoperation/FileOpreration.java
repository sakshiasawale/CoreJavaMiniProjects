package com.fileoperation;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.model.Vehicle;



public class FileOpreration {

	public static void saveVehicleDetails(Vehicle vehicle) throws IOException
	{
		FileWriter filewriter = new FileWriter("vehicle.txt", true);
		BufferedWriter bufferedwriter = new BufferedWriter(filewriter);
		System.out.println(vehicle);
		bufferedwriter.write(vehicle.getVehicle_no()+" "+vehicle.getOwner_name()+" "+vehicle.getVehicle_type());
		bufferedwriter.newLine();
		bufferedwriter.close();
		System.out.println("Vehicle Details are Add......");
	}
	
	public static void getAllVehicles() throws IOException 
	{
		FileReader filereader = new FileReader("vehicle.txt") ;
		BufferedReader bufferedreader = new BufferedReader(filereader);
		String data;
		System.out.println("------------------------");
		System.out.println("    ALL VEHICLE DETAILS ");
		System.out.println("------------------------");
		while((data =bufferedreader.readLine()) != null)
		{
			System.out.println(data);
		}
		bufferedreader.close();
	}
	
	public static void fileInformation()
	{
		File file = new File("vehicle.txt");
		System.out.println(file.getName());
		System.out.println(file.getPath());
		System.out.println(file.getTotalSpace());
		System.out.println(file.getUsableSpace());
	}
	
	public static void backupFile() throws IOException 
	{
		FileInputStream fileinputstream = new FileInputStream("vehicle.txt");
		FileOutputStream fileoutputstream  = new FileOutputStream("vehicle_backup.txt");
		int data;
		while((data = fileinputstream.read()) != -1)
		{
			fileoutputstream.write(data);
		}
		fileinputstream.close();
		fileoutputstream.close();
		System.out.println("Backup File is Created........");
	}
	
	public static void deleteFile() {
		File file = new File("vehicle.txt");
		if(file.exists())
		{
			if(file.delete())
			{
				System.out.println("File is Deleted....");
			}
			else
			{
				System.out.println("File Not Deleted....");
			}
		}
	}
}
