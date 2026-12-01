package com.service;

import java.io.IOException;
import java.util.Scanner;

import com.fileoperation.FileOpreration;
import com.model.Vehicle;
import com.serviceimpl.ParkingLotInterface;
import com.validation.Validation;

public class Parking implements ParkingLotInterface {

	private Vehicle[] parkingSpaces = new Vehicle[5];

	private int count = 0;

	Scanner sc = new Scanner(System.in);


	@Override
	public void addVehicle() {

		
		Vehicle vehicle = new Vehicle();
		
//		System.out.println("Enter Your Vehicle No : ");
		String vehicle_no = Validation.vehicle_no();
		vehicle.setVehicle_no(vehicle_no);
		
		
//		System.out.println("Enter Your Vehicle Owner Name : ");
		String owner_name = Validation.owner_name();
		vehicle.setOwner_name(owner_name);
		
		
//		System.out.println("Enter Your Vehicle Type : ");
		
		String vehicle_type = Validation.vehicle_type();
		vehicle.setVehicle_type(vehicle_type);
		
		parkingSpaces[count]=vehicle;
		count++;
		
		try {
			FileOpreration.saveVehicleDetails(vehicle);
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void displayVehicles() {
		for(Vehicle v :parkingSpaces)
		{
			if(v != null)
			{
				System.out.println(v);
			}
			
		}

	}

	@Override
	public void searchVehicles() {

		System.out.println("Enter Vehicle number You want to serach");
		String vn=sc.next();
		for(Vehicle vehicle:parkingSpaces)
		{
			if(vehicle != null && vehicle.getVehicle_no().equals(vn))
			{
				System.out.println(vehicle);
			}
		}
	}


	@Override
	public void countVehiclesByType() {
		
		System.out.println("Enter Vehicle Type You want to serach");
		String vt=sc.next();
		int count1 = 0;
		for(Vehicle vehicle:parkingSpaces)
		{
			if(vehicle != null && vehicle.getVehicle_type().equals(vt))
			{
				System.out.println(vehicle);
				count1++;
				
			}
			
		}
		System.out.println(count1);
	}

}
