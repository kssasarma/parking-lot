package com.kssasarma.models;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ParkingLot extends BaseModel {
	private List<ParkingFloor> parkingfloors;
	private List<Gate> gates;
	private int capacity;
}
