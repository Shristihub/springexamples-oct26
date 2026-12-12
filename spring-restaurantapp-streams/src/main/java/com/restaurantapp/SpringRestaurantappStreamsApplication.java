package com.restaurantapp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.restaurantapp.model.Restaurant;
import com.restaurantapp.model.enums.RestaurantType;
import com.restaurantapp.service.IRestaurantService;

@SpringBootApplication
public class SpringRestaurantappStreamsApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringRestaurantappStreamsApplication.class, args);
	}

	private IRestaurantService restaurantService;

	@Autowired
	public void setRestaurantService(IRestaurantService restaurantService) {
		this.restaurantService = restaurantService;
	}

	@Override
	public void run(String... args) throws Exception {
		restaurantService.getAllRestaurants().forEach(System.out::println);
		System.out.println();
		System.out.println("By City");
		try {
			restaurantService.getByCity("Bangalore").forEach(System.out::println);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println("hello");

		restaurantService.getByCuisine("chinese").forEach(System.out::println);
		
		restaurantService.getByTypeAndCuisine(RestaurantType.VEG,"south indian");
		
	}

}
