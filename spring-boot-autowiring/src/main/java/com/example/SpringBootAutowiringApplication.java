package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.auto.Institute;
import com.example.javabased.Billing;

@SpringBootApplication
public class SpringBootAutowiringApplication implements CommandLineRunner{

   public static void main(String[] args) {
		SpringApplication.run(SpringBootAutowiringApplication.class, args);
	}

	@Autowired
	private Institute institute;
	
	@Autowired
	private Billing billing;
	
	@Override
	public void run(String... args) throws Exception {
		System.out.println("Get Course Details");
		institute.getAllDetails("cloud");
		institute.getAllDetails("be");
		institute.getAllDetails("fe");
		
		System.out.println();
		billing.clearBills(2000);
		
		
	}

}
