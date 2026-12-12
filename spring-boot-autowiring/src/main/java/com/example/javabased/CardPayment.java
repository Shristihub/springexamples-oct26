package com.example.javabased;

// no annotation needed
public class CardPayment implements IPayment {

	@Override
	public void doPayment(double amount) {
		System.out.println("Paying through credit card "+amount);
	}

}
