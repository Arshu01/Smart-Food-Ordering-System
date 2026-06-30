package com.smartfood.daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.smartfood.dao.RestaurantDao;
import com.smartfood.model.Restaurant;
import com.smartfood.utility.DbConnection;

public class RestaurantDaoImpl implements RestaurantDao {

	private Connection con;

	String ADD_RESTAURANT =
			"INSERT INTO restaurant(name,admin_id,address,cuisineType,rating,eta,imageUrl,isAvailable) VALUES(?,?,?,?,?,?,?,?)";

	String GET_RESTAURANT =
			"SELECT * FROM restaurant WHERE restaurantId=?";

	String UPDATE_RESTAURANT =
			"UPDATE restaurant SET name=?,admin_id=?,address=?,cuisineType=?,rating=?,eta=?,imageUrl=?,isAvailable=? WHERE restaurantId=?";

	String DELETE_RESTAURANT =
			"DELETE FROM restaurant WHERE restaurantId=?";

	String FETCH_ALL_RESTAURANTS =
			"SELECT * FROM restaurant";

	public RestaurantDaoImpl() {
		con = DbConnection.getConnection();
	}

	@Override
	public void addRestaurant(Restaurant restaurant) {

		try (PreparedStatement pstmt =
					 con.prepareStatement(ADD_RESTAURANT)) {

			pstmt.setString(1, restaurant.getName());
			pstmt.setInt(2, restaurant.getAdminId());
			pstmt.setString(3, restaurant.getAddress());
			pstmt.setString(4, restaurant.getCuisineType());
			pstmt.setDouble(5, restaurant.getRating());
			pstmt.setInt(6, restaurant.getEta());
			pstmt.setString(7, restaurant.getImageUrl());
			pstmt.setBoolean(8, restaurant.isAvailable());

			pstmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public Restaurant getRestaurant(int restaurantId) {

		Restaurant restaurant = null;

		try (PreparedStatement pstmt =
					 con.prepareStatement(GET_RESTAURANT)) {

			pstmt.setInt(1, restaurantId);

			ResultSet result = pstmt.executeQuery();

			if (result.next()) {

				int id = result.getInt("restaurantId");
				String name = result.getString("name");
				int adminId = result.getInt("admin_id");
				String address = result.getString("address");
				String cuisineType = result.getString("cuisineType");
				double rating = result.getDouble("rating");
				int eta = result.getInt("eta");
				String imageUrl = result.getString("imageUrl");
				boolean isAvailable = result.getBoolean("isAvailable");

				restaurant = new Restaurant(id, name, adminId,
						address, cuisineType, rating,
						eta, imageUrl, isAvailable);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return restaurant;
	}

	@Override
	public void updateRestaurant(Restaurant restaurant) {

		try (PreparedStatement pstmt =
					 con.prepareStatement(UPDATE_RESTAURANT)) {

			pstmt.setString(1, restaurant.getName());
			pstmt.setInt(2, restaurant.getAdminId());
			pstmt.setString(3, restaurant.getAddress());
			pstmt.setString(4, restaurant.getCuisineType());
			pstmt.setDouble(5, restaurant.getRating());
			pstmt.setInt(6, restaurant.getEta());
			pstmt.setString(7, restaurant.getImageUrl());
			pstmt.setBoolean(8, restaurant.isAvailable());
			pstmt.setInt(9, restaurant.getRestaurantId());

			pstmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteRestaurant(int restaurantId) {

		try (PreparedStatement pstmt =
					 con.prepareStatement(DELETE_RESTAURANT)) {

			pstmt.setInt(1, restaurantId);

			pstmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Restaurant> getAllRestaurants() {

		List<Restaurant> restaurants = new ArrayList<>();
		Restaurant restaurant = null;

		try (PreparedStatement pstmt =
					 con.prepareStatement(FETCH_ALL_RESTAURANTS);

			 ResultSet result = pstmt.executeQuery()) {

			while (result.next()) {

				int id = result.getInt("restaurantId");
				String name = result.getString("name");
				int adminId = result.getInt("admin_id");
				String address = result.getString("address");
				String cuisineType = result.getString("cuisineType");
				double rating = result.getDouble("rating");
				int eta = result.getInt("eta");
				String imageUrl = result.getString("imageUrl");
				boolean isAvailable = result.getBoolean("isAvailable");

				restaurant = new Restaurant(id, name, adminId,
						address, cuisineType, rating,
						eta, imageUrl, isAvailable);

				restaurants.add(restaurant);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return restaurants;
	}
}