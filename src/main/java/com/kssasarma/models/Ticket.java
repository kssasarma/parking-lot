package com.kssasarma.models;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Ticket extends BaseModel {
	private ParkingSpot partkingSpot;
	private LocalDateTime entryTime;
	private Vehicle vehicle;
	private Gate gate;
	private Operator operator;
}
