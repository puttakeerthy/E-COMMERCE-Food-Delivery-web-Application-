package com.tap.dao;

import java.util.List;

import com.tap.model.Order;

public interface OrderDAO {

	public List<Order> getAllOrders();
	public List<Order> getOrderById(int orderid);
	public int addOrder(Order order);
	public int updateOrder(Order order);
	public int deleteOrder(int orderid);
}
