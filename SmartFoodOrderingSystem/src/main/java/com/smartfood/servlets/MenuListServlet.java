package com.smartfood.servlets;

import java.io.IOException;
import java.util.List;

import com.smartfood.dao.MenuDao;
import com.smartfood.dao.RestaurantDao;
import com.smartfood.daoimpl.MenuDaoImpl;
import com.smartfood.daoimpl.RestaurantDaoImpl;
import com.smartfood.model.Menu;
import com.smartfood.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menuList")
public class MenuListServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private MenuDao menuDao;
    private RestaurantDao restaurantDao;

    @Override
    public void init() throws ServletException {

        menuDao = new MenuDaoImpl();
        restaurantDao = new RestaurantDaoImpl();

    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            String restaurantIdParam =
                    request.getParameter("restaurantId");

            if (restaurantIdParam == null ||
                restaurantIdParam.trim().isEmpty()) {

                response.sendRedirect("restaurants");
                return;
            }

            int restaurantId =
                    Integer.parseInt(restaurantIdParam);


            // Get menu items

            List<Menu> menus =
                    menuDao.getMenusByRestaurant(restaurantId);


            // Get restaurant details

            Restaurant restaurant =
                    restaurantDao.getRestaurant(restaurantId);


            // Send data to JSP

            request.setAttribute(
                    "menus",
                    menus
            );

            request.setAttribute(
                    "restaurant",
                    restaurant
            );

            request.setAttribute(
                    "restaurantId",
                    restaurantId
            );

            request.setAttribute(
                    "activePage",
                    "restaurants"
            );


            // Open MenuList JSP

            request.getRequestDispatcher(
                    "MenuList.jsp"
            ).forward(request, response);


        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect("restaurants");

        }

    }


    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);

    }

}