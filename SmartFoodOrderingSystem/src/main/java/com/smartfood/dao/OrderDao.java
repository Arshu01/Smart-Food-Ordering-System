package com.smartfood.dao;

import java.util.List;
import com.smartfood.model.Orders;

public interface OrderDao {

	void addOrder(Orders order);

	Orders getOrder(int orderId);

	void updateOrder(Orders order);

	void deleteOrder(int orderId);

	List<Orders> getAllOrders();
}