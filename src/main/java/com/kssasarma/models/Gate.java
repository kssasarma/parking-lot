package com.kssasarma.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Gate extends BaseModel{
	private int gateNumber;
	private Operator operator;
	private GateStatus status;
	private GateType gateType;
}
