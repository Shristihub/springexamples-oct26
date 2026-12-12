package com.restaurantapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.restaurantapp.exceptions.RestaurantNotFoundException;
import com.restaurantapp.model.Restaurant;
import com.restaurantapp.model.enums.RestaurantType;
import com.restaurantapp.util.RestaurantUtil;

@Service
public class RestaurantServiceImpl implements IRestaurantService {
	
	// sort every methof by restaurant name
	private RestaurantUtil restaurantUtil;
	
	public RestaurantServiceImpl(RestaurantUtil restaurantUtil) {
		super();
		this.restaurantUtil = restaurantUtil;
	}

	@Override
	public List<Restaurant> getAllRestaurants() {
		return restaurantUtil.showRestaurants();
	}

	@Override
	public List<Restaurant> getByCity(String city) {
		
		List<Restaurant> restaurants = restaurantUtil.showRestaurants()
				.stream()
				.filter(restaurant->restaurant.getCity().equals(city))
				// sort by name - use comparator method
				.sorted((r1,r2)->r1.getRestaurantName().compareTo(r2.getRestaurantName()))
				.toList();
		if(restaurants.isEmpty())
			throw new RestaurantNotFoundException("res not found");
		return restaurants;
	}

	@Override
	public List<Restaurant> getByLesserCost(double cost) {
		
		return null;
	}

	@Override
	public List<Restaurant> getByType(String type) {
		
		return null;
	}

	@Override
	public List<Restaurant> getByTypeAndCity(RestaurantType type, String city) {
		
		return null;
	}

	@Override
	public List<Restaurant> getByCuisine(String cuisine) {
		
		return null;
	}

	@Override
	public List<Restaurant> getByTypeAndCuisine(RestaurantType type, String cuisine) {
		
		return null;
	}

	@Override
	public Restaurant getById(int restaurantId) {
		// use orelse throw
		return null;
	}

	@Override
	public List<Restaurant> getByNameContains(String name) {
		
		return null;
	}

	@Override
	public List<String> getByTypeCuisine(RestaurantType type, String cuisine) {
		
		return null;
	}

}
