package com.restaurantapp.model;

import com.restaurantapp.model.enums.RestaurantType;

public class Restaurant {

	private String restaurantName;
	private Integer restaurantId;
	private String city;
	private String cuisine; // SI,NI,ITALIAN,CONTINENTAL,CHINESE
	//datatype as enum
	private RestaurantType type; //VEG, NONVEG
	private int ratings;
	private double costForTwo;
	
	public Restaurant() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Restaurant(String restaurantName, Integer restaurantId, String city, String cuisine, RestaurantType type,
			int ratings, double costForTwo) {
		super();
		this.restaurantName = restaurantName;
		this.restaurantId = restaurantId;
		this.city = city;
		this.cuisine = cuisine;
		this.type = type;
		this.ratings = ratings;
		this.costForTwo = costForTwo;
	}
	

	public String getRestaurantName() {
		return restaurantName;
	}

	public void setRestaurantName(String restaurantName) {
		this.restaurantName = restaurantName;
	}

	public Integer getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(Integer restaurantId) {
		this.restaurantId = restaurantId;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getCuisine() {
		return cuisine;
	}

	public void setCuisine(String cuisine) {
		this.cuisine = cuisine;
	}

	public RestaurantType getType() {
		return type;
	}

	public void setType(RestaurantType type) {
		this.type = type;
	}

	public int getRatings() {
		return ratings;
	}

	public void setRatings(int ratings) {
		this.ratings = ratings;
	}

	public double getCostForTwo() {
		return costForTwo;
	}

	public void setCostForTwo(double costForTwo) {
		this.costForTwo = costForTwo;
	}

	@Override
	public String toString() {
		return "Restauarant [restaurantName=" + restaurantName + ", restaurantId=" + restaurantId + ", city=" + city
				+ ", cuisine=" + cuisine + ", type=" + type + ", ratings=" + ratings + ", costForTwo=" + costForTwo
				+ "]";
	}
	
	
}
