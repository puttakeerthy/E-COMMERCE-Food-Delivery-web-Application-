package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.RestaurantDAO;
import com.tap.model.Restaurant;
import com.tap.util.DBConnection;

public class RestaurantDaoImpl implements RestaurantDAO {

	static String Insert="INSERT INTO tap_food.restaurant (\r\n" + //
				"    name,\r\n" + //
				"    address,\r\n" + //
				"    phoneNumber,\r\n" + //
				"    cuisineType,\r\n" + //
				"    deliveryTime,\r\n" + //
				"    admineUserId,\r\n" + //
				"    rating,\r\n" + //
				"    isActive\r\n" + //
				") VALUES (\r\n" + //
				"    ?, ?, ?, ?, ?, ?, ?, ?\r\n" + //
				")";
	private static String Update="UPDATE tap_food.restaurant\r\n" + //
				"SET\r\n" + //
				"    name = ?,\r\n" + //
				"    address = ?,\r\n" + //
				"    phoneNumber = ?,\r\n" + //
				"    cuisineType = ?,\r\n" + //
				"    deliveryTime = ?,\r\n" + //
				"    admineUserId = ?,\r\n" + //
				"    rating = ?,\r\n" + //
				"    isActive = ?\r\n" + //
				"WHERE restaurantId = ?";
	private static String select="SELECT * FROM tap_food.restaurant WHERE restaurantId = ?";
	private static String delete="DELETE FROM tap_food.restaurant WHERE restaurantId = ?";
	private static String selectAll="SELECT * FROM tap_food.restaurant";
	@Override
	public int addRestaurant(Restaurant restaurant) {
		
		int res=0;
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(Insert);) {
			
			pstmt.setString(1, restaurant.getName());
			pstmt.setString(2,restaurant.getAddress());
			pstmt.setString(3, restaurant.getPhoneNumber());
			pstmt.setString(4, restaurant.getCuisineType());
			pstmt.setString(5, restaurant.getDeliveryTime());
			pstmt.setInt(6, restaurant.getAdminUserId());
			pstmt.setInt(7, restaurant.getRating());
			pstmt.setString(8, restaurant.getIsActive());
			
			res=pstmt.executeUpdate();
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public int updateRestaurant(Restaurant restaurant) {
		int result=0;
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(Update);)
		{
			pstmt.setString(1, restaurant.getName());
			pstmt.setString(2,restaurant.getAddress());
			pstmt.setString(3, restaurant.getPhoneNumber());
			pstmt.setString(4, restaurant.getCuisineType());
			pstmt.setString(5, restaurant.getDeliveryTime());
			pstmt.setInt(6, restaurant.getAdminUserId());
			pstmt.setInt(7, restaurant.getRating());
			pstmt.setString(8, restaurant.getIsActive());
			
			pstmt.setInt(9,restaurant.getRestaurentId());
			result=pstmt.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public int delectRestaurant(int id) {
		int res=0;
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(delete);)
		{
			pstmt.setInt(1, id);
			
			res=pstmt.executeUpdate();
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public Restaurant getRestaurant(int id) {
		Restaurant r=null;
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(select);){
			
			pstmt.setInt(1, id);
			
			ResultSet result=pstmt.executeQuery();
			while(result.next())
			{
			int resid=result.getInt("restaurantId");
			String name=result.getString("name");
			String address=result.getString("address");
			String phoneNum=result.getString("phoneNumber");
			String cuisineType=result.getString("cuisineType");
			String deliveryTime=result.getString("deliveryTime");
			int admineUserId=result.getInt("admineUserId");
			int rating=result.getInt("rating");
			String isActive=result.getString("isActive");
			r=new Restaurant(resid,name,address,phoneNum,cuisineType,deliveryTime,admineUserId,rating,isActive);
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return r;
	}

	@Override
	public List<Restaurant> getAllRestaurant() {
		List<Restaurant> list=new ArrayList<>();
		Restaurant r=null;
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(selectAll);)
		{
			ResultSet result=pstmt.executeQuery();
			
			while(result.next())
			{
				int resid=result.getInt("restaurantId");
				String name=result.getString("name");
				String address=result.getString("address");
				String phoneNum=result.getString("phoneNumber");
				String cuisineType=result.getString("cuisineType");
				String deliveryTime=result.getString("deliveryTime");
				int admineUserId=result.getInt("admineUserId");
				int rating=result.getInt("rating");
				String isActive=result.getString("isActive");
				String imagePath=result.getString("imagePath");
				r=new Restaurant(resid,name,address,phoneNum,cuisineType,deliveryTime,admineUserId,rating,isActive,imagePath);
				list.add(r);
			}
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

}
