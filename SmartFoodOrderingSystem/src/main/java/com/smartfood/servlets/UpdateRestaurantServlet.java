package com.smartfood.servlets;

import java.io.IOException;

import com.smartfood.dao.RestaurantDao;
import com.smartfood.daoimpl.RestaurantDaoImpl;
import com.smartfood.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateRestaurant")
public class UpdateRestaurantServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private RestaurantDao restaurantDao;

	@Override
	public void init() throws ServletException {

		restaurantDao = new RestaurantDaoImpl();

	}

	@Override
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		try {

			int restaurantId = Integer.parseInt(
					request.getParameter("restaurantId"));

			String name = request.getParameter("name");

			int adminId = Integer.parseInt(
					request.getParameter("adminId"));

			String address = request.getParameter("address");

			String cuisineType = request.getParameter("cuisineType");

			double rating = Double.parseDouble(
					request.getParameter("rating"));

			int eta = Integer.parseInt(
					request.getParameter("eta"));

			String imageUrl = request.getParameter("imageUrl");

			boolean isAvailable = Boolean.parseBoolean(
					request.getParameter("isAvailable"));

			Restaurant restaurant = new Restaurant(

					restaurantId,

					name,

					adminId,

					address,

					cuisineType,

					rating,

					eta,

					imageUrl,

					isAvailable

			);

			restaurantDao.updateRestaurant(restaurant);

			response.sendRedirect("restaurants");

		}
		catch (Exception e) {

			e.printStackTrace();

			response.sendRedirect("restaurants");

		}

	}

	@Override
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		doPost(request, response);

	}
}