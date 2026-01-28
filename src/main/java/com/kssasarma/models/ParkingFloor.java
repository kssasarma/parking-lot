package com.kssasarma.models;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ParkingFloor extends BaseModel {

	// List of spots available
	private List<ParkingSpot> parkingSpots;

	// Which floor we are in
	private int floorNumber;
}
