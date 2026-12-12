package com.example.javabased;

// no annotation needed
public class NetBanking implements IPayment {

	@Override
	public void doPayment(double amount) {
		System.out.println("Paying through netbanking "+amount);
	}

}
