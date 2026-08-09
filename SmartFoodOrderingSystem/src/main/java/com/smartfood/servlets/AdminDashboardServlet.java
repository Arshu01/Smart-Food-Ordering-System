package com.smartfood.servlets;

import java.io.IOException;

import com.smartfood.dao.MenuDao;
import com.smartfood.dao.OrderDao;
import com.smartfood.dao.RestaurantDao;
import com.smartfood.dao.UserDao;
import com.smartfood.daoimpl.MenuDaoImpl;
import com.smartfood.daoimpl.OrderDaoImpl;
import com.smartfood.daoimpl.RestaurantDaoImpl;
import com.smartfood.daoimpl.UserDaoImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/adminDashboard")
public class AdminDashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private RestaurantDao restaurantDao;
    private MenuDao menuDao;
    private UserDao userDao;
    private OrderDao orderDao;

    @Override
    public void init() throws ServletException {

        restaurantDao = new RestaurantDaoImpl();
        menuDao = new MenuDaoImpl();
        userDao = new UserDaoImpl();
        orderDao = new OrderDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("restaurantCount",
                restaurantDao.getAllRestaurants().size());

        request.setAttribute("menuCount",
                menuDao.getAllMenus().size());

        request.setAttribute("customerCount",
                userDao.getAllUsers().size());

        request.setAttribute("orderCount",
                orderDao.getAllOrders().size());

        request.setAttribute("activePage", "dashboard");

        request.getRequestDispatcher("AdminDashboard.jsp")
               .forward(request, response);
    }
}