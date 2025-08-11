package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.tap.dao.OrderDAO;
import com.tap.model.Order;
import com.tap.util.DBConnection;

public class OrderDaoImpl implements OrderDAO {

	private String insert="INSERT INTO \"tap_food.order\" (restaurantId, userId, orderDate, totalAmount, status, paymentMode)\r\n" + //
				"VALUES (?, ?, ?, ?, ?, ?)";
	private String getAllOrders="SELECT * FROM \"tap_food.order\"";
	private String getById="SELECT * FROM \"tap_food.order\" WHERE orderId = ?";
	private String update="UPDATE \"order\"\n" + //
				"SET orderId     = ?,\n" + //
				"    restaurantId = ?,\n" + //
				"    userId       = ?,\n" + //
				"    orderDate    = ?,\n" + //
				"    totalAmount  = ?,\n" + //
				"    status       = ?,\n" + //
				"    paymentMode  = ?;";
	private String delete="DELETE FROM \"tap_food.order\" WHERE orderId = ?";

	@Override
	public List<Order> getAllOrders() {
		List<Order> list=null;
		Order order=null;
	    try(Connection con=DBConnection.getConnection();
		PreparedStatement pstmt= con.prepareStatement(getAllOrders);) {
		ResultSet res= pstmt.executeQuery();
		while(res.next()) {
			order=new Order(res.getInt(1),res.getInt(2),res.getInt(3),res.getString(4),res.getDouble(5),res.getString(6),res.getString(7));
			list.add(order);
		}
	    }catch(SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<Order> getOrderById(int orderid) {
		List<Order> list=null;
		Order o=null;
		try(Connection con=DBConnection.getConnection();
			PreparedStatement pstmt= con.prepareStatement(getById);) {
			pstmt.setInt(1, orderid);
			ResultSet res= pstmt.executeQuery();
			while(res.next()) {
				o=new Order(res.getInt(1),res.getInt(2),res.getInt(3),res.getString(4),res.getDouble(5),res.getString(6),res.getString(7));	
				list.add(o);
			}		
			
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
			return list;
		}
	

	@Override
	public int addOrder(Order order) {
		int res=0;
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(insert);)
		{
			pstmt.setInt(1, order.getRestaurantId());
			pstmt.setInt(2, order.getUserId());
			pstmt.setString(3,order.getOrderDate());
			pstmt.setDouble(4,order.getTotalAmount());
			pstmt.setString(5,order.getStatus());
			pstmt.setString(6, order.getPaymentMode());
			
			res=pstmt.executeUpdate();
			
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
		
	}

	@Override
	public int updateOrder(Order order) {
		int res=0;
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt= con.prepareStatement(update);) {	
				pstmt.setInt(1, order.getOrderId());
				pstmt.setInt(2, order.getRestaurantId());
				pstmt.setInt(3,order.getUserId());	
				pstmt.setString(4, order.getOrderDate());
				pstmt.setDouble(5, order.getTotalAmount());
				pstmt.setString(6, order.getStatus());
				pstmt.setString(7, order.getPaymentMode());
				
				res=pstmt.executeUpdate();
				
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
		
	}

	@Override
	public int deleteOrder(int orderid) {
		int res=0;
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt= con.prepareStatement(delete);) {	
				pstmt.setInt(1, orderid);
				res=pstmt.executeUpdate();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return res;
	}

}
