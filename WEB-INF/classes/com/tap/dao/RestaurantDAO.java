package com.tap.dao;

import java.util.List;

import com.tap.model.Restaurant;

public interface RestaurantDAO {

	int addRestaurant(Restaurant restaurant);
	
	int updateRestaurant(Restaurant restaurant);
	
	int delectRestaurant(int id);
	
	Restaurant getRestaurant(int id);
	
	List<Restaurant> getAllRestaurant();
	
	
}
