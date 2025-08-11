package com.tap.dao;

import java.util.List;

import com.tap.model.OrderItem;

public interface OrderItemDAO {

	List<OrderItem> getAllOrderItem();
	List<OrderItem> getOrderItemById(int orderItemId);
	int addOrderItem(OrderItem o);
	public int updateOrderItem(OrderItem orderItem);
	public int deleteOrderItem(int orderItemId);
	
}
