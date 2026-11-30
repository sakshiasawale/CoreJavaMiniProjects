package com.model;

public class Vehicle {

	private String vehicle_no;
	private String owner_name;
	private String vehicle_type;

	public String getVehicle_no() {
		return vehicle_no;
	}

	public void setVehicle_no(String vehicle_no) {
		this.vehicle_no = vehicle_no;
	}

	public String getOwner_name() {
		return owner_name;
	}

	public void setOwner_name(String owner_name) {
		this.owner_name = owner_name;
	}

	public String getVehicle_type() {
		return vehicle_type;
	}

	public void setVehicle_type(String vehicle_type) {
		this.vehicle_type = vehicle_type;
	}

	@Override
	public String toString() {
		return "Vehicle [vehicle_no=" + vehicle_no + ", owner_name=" + owner_name + ", vehicle_type=" + vehicle_type
				+ "]";
	}

}
