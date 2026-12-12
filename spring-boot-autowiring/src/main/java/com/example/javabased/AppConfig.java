package com.example.javabased;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;


// a class having bean definitions
// the IoCContainer will create object of this class also 
@Configuration
public class AppConfig {

	//create bean definitions
	// create methods annotated with @Bean that returns an object
	// the method name will the spring bean name
	
	@Bean
	CardPayment cardPay() {
		return new CardPayment();
	}
	
	@Bean
	@Primary
	UpiPayment upiPay() {
		return new UpiPayment();
	}
	@Bean
	NetBanking netbanking() {
		return new NetBanking();
	}
	@Bean
	Billing billing() {
	  return new Billing();	
	}
}
