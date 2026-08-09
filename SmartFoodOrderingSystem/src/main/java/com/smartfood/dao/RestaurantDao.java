package com.smartfood.dao;

import java.util.List;
import com.smartfood.model.Restaurant;

public interface RestaurantDao {

	void addRestaurant(Restaurant restaurant);

	Restaurant getRestaurant(int restaurantId);

	void updateRestaurant(Restaurant restaurant);

	void deleteRestaurant(int restaurantId);

	List<Restaurant> getAllRestaurants();
	
	List<Restaurant> searchRestaurant(String keyword);
}