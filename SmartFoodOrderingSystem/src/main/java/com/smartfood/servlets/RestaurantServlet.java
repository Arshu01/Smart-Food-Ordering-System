package com.smartfood.servlets;

import java.io.IOException;
import java.util.List;
import com.smartfood.daoimpl.RestaurantDaoImpl;
import com.smartfood.model.Restaurant;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/restaurant")
public class RestaurantServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			 {

		 RestaurantDaoImpl restaurantDaoimpl=new  RestaurantDaoImpl();
		List<Restaurant> restaurants = restaurantDaoimpl.getAllRestaurants();

		request.setAttribute("restaurants", restaurants);

		RequestDispatcher dispatcher = request.getRequestDispatcher("Restaurant.jsp");
		try {
			dispatcher.forward(request, response);
		} catch (ServletException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}