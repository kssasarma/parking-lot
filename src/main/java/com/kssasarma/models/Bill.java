package com.kssasarma.models;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Bill extends BaseModel{
	private LocalDateTime billTime;
	private Ticket ticket;
	private Operator operator;
	private Gate gate;
	private int billAmount;
	private Payment payment;
	private List<Payment> payments;
}
