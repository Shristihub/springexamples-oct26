package com.example.javabased;

// no annotation needed
public class UpiPayment implements IPayment {

	@Override
	public void doPayment(double amount) {
		System.out.println("Paying through UPI "+amount);
	}

}
