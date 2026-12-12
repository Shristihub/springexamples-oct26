package com.example.javabased;

import org.springframework.beans.factory.annotation.Autowired;

public class Billing {

	@Autowired
	IPayment payment;
	
	public void clearBills(double amount) {
		System.out.println("Paying Electricity and mobile bills");
		payment.doPayment(amount);
	}
}
