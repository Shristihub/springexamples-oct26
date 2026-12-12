package com.restaurantapp.model.enums;

public enum Cuisine {

	SI("SOUTH INDIAN"), 
	NI("NORTH INDIAN"), 
	It("ITALIAN"), 
	CHINESE("CHINESE"), 
	CONTINENTAL("CONTINENTAL");

	private String cuisineName; // property;
	// create constructor to assign the value
	private Cuisine(String cuisineName) {
		this.cuisineName = cuisineName;
	}
	// create a getter method to get the property
	public String getCuisineName() {
		return cuisineName;
	}

}

