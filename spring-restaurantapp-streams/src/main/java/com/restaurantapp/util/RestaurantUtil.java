package com.restaurantapp.util;

import java.util.List;

import org.springframework.stereotype.Component;

import com.restaurantapp.model.Restaurant;
import com.restaurantapp.model.enums.Cuisine;
import com.restaurantapp.model.enums.RestaurantType;

@Component
public class RestaurantUtil {
	
	public List<Restaurant> showRestaurants(){
		return List.of(
		
	new Restaurant("A2B", 1,"Bangalore",Cuisine.SI.getCuisineName(),RestaurantType.VEG,4,500),
	new Restaurant("Hotel Empire", 2,"Bangalore",Cuisine.NI.getCuisineName(),RestaurantType.NONVEG,4,1500),
	new Restaurant("Hotel Sangeetha", 3,"Chennai",Cuisine.SI.getCuisineName(),RestaurantType.VEG,4,800),
	new Restaurant("Main Land China", 3,"Bangalore",Cuisine.CHINESE.getCuisineName(),RestaurantType.NONVEG,4,2000)
	);		
	}

}
