package com.kssasarma.models;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ParkingSpot extends BaseModel {
	private int number;
	private List<VehicleType> supportedVehicles;
	private ParkingSpotStatus status;
	private Vehicle vehicle;
}
