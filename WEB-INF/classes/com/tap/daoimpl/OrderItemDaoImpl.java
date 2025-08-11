package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.tap.dao.OrderItemDAO;
import com.tap.model.OrderItem;
import com.tap.util.DBConnection;

public class OrderItemDaoImpl implements OrderItemDAO{

	private String getAllOrderItem="SELECT * FROM tap_food.orderitem";
	private String getById="SELECT * FROM tap_food.orderitem WHERE orderItemId = ?";
	private String Insert="INSERT INTO tap_food.orderitem (orderItemId, orderId, menuId, quantity, totalAmount) VALUES (?, ?, ?, ?, ?)";
	private String update="UPDATE tap_food.orderitem\r\n" + //
				"SET orderId     = ?,\r\n" + //
				"    menuId      = ?,\r\n" + //
				"    quantity    = ?,\r\n" + //
				"    totalAmount = ?\r\n" + //
				"WHERE orderItemId = ?;\r\n" + //
				"";
	private String Delete="DELETE FROM tap_food.orderitem WHERE orderItemId = ?";

	@Override
	public List<OrderItem> getAllOrderItem() {
		List<OrderItem> list=null;
		OrderItem orderItem=null;
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt= con.prepareStatement(getAllOrderItem);) {
			ResultSet res= pstmt.executeQuery();
			while(res.next()) {
				orderItem=new OrderItem(res.getInt(1),res.getInt(2),res.getInt(3),res.getInt(4),res.getDouble(5));
				list.add(orderItem);
			}

		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<OrderItem> getOrderItemById(int orderItemId) {
		List<OrderItem> list=null;
		OrderItem orderItem=null;
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt= con.prepareStatement(getById);) {
			pstmt.setInt(1, orderItemId);
			ResultSet res= pstmt.executeQuery();
			while(res.next()) {
				orderItem=new OrderItem(res.getInt(1),res.getInt(2),res.getInt(3),res.getInt(4),res.getDouble(5));
				list.add(orderItem);
			}

		}
		catch (SQLException e) {

			e.printStackTrace();
		}
		return list;
	}

	@Override
	public int addOrderItem(OrderItem order) {
		int res=0;
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt= con.prepareStatement(Insert);) {
			pstmt.setInt(1, order.getOrderItemId());
			pstmt.setInt(2, order.getOrderId());
			pstmt.setInt(3, order.getMenuId());
			pstmt.setInt(4, order.getQuantity());
			pstmt.setDouble(5, order.getTotalAmount());
			res = pstmt.executeUpdate();

		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public int updateOrderItem(OrderItem orderItem) {
		int res=0;
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt= con.prepareStatement(update);) {
			pstmt.setInt(1, orderItem.getOrderItemId());
			pstmt.setInt(2, orderItem.getOrderId());
			pstmt.setInt(3, orderItem.getMenuId());
			pstmt.setInt(4, orderItem.getQuantity());
			pstmt.setDouble(5, orderItem.getTotalAmount());
			res = pstmt.executeUpdate();



		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public int deleteOrderItem(int orderItemId) {
		int res=0;
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt= con.prepareStatement(Delete);) {
			pstmt.setInt(1, orderItemId);
			res= pstmt.executeUpdate();


		} catch (SQLException e) {

			e.printStackTrace();
		}
		return res;
	}

}
