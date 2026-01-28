package com.kssasarma.models;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Payment extends BaseModel {
	private String paymentId;
	private PaymentMode paymentMode;
	private String amount;
	private PaymentStatus status;
	private String refId;
	private Bill bill;
	private LocalDateTime paymentDate;
}
