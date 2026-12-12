package com.restaurantapp.service;

import java.util.List;

import com.restaurantapp.exceptions.RestaurantNotFoundException;
import com.restaurantapp.model.Restaurant;
import com.restaurantapp.model.enums.RestaurantType;

public interface IRestaurantService {
	
	List<Restaurant> getAllRestaurants();
	List<Restaurant> getByCity(String city) throws RestaurantNotFoundException;
	
	// get by cost for two lesser than 1000
	List<Restaurant> getByLesserCost(double cost)throws RestaurantNotFoundException;
	// get all veg restaurant details
	List<Restaurant> getByType(String type) throws RestaurantNotFoundException;
	
	// get by veg type and bangalore city
	List<Restaurant> getByTypeAndCity(RestaurantType type,String city) throws RestaurantNotFoundException;
	
	// get by italian cuisine
	List<Restaurant> getByCuisine(String cuisine) throws RestaurantNotFoundException;
	
	// veg restaurant with SI cuisine
	List<Restaurant> getByTypeAndCuisine(RestaurantType type, String cuisine) throws RestaurantNotFoundException;
	
	// get the restaurants having the name containing Udupi
	List<Restaurant> getByNameContains(String name) throws RestaurantNotFoundException;
   
   // get all veg restaurant names by type and cuisine
   List<String>	getByTypeCuisine(RestaurantType type, String cuisine) throws RestaurantNotFoundException;

   // get one restaurant
   Restaurant getById(int restaurantId) throws RestaurantNotFoundException;
	
}
