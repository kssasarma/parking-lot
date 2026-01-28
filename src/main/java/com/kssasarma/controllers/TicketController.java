package com.kssasarma.controllers;

import com.kssasarma.models.Gate;
import com.kssasarma.models.Vehicle;

public class TicketController {
	public void generateTicket(Vehicle vehicle, Gate gate) {
		// Logic to generate a parking ticket for the vehicle
		System.out.println("Generating ticket for vehicle: " + vehicle.getRegistrationNumber());
	}
}
