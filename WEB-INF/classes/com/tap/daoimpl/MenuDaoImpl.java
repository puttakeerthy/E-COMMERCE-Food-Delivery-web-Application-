package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.MenuDAO;
import com.tap.model.Menu;
import com.tap.util.DBConnection;

public class MenuDaoImpl implements MenuDAO {

	private static String insert="INSERT INTO tap_food.menu (restaurantId, itemName, description, price, isAvailable, ratings) VALUES (?, ?, ?, ?, ?, ?)";
	private String select="SELECT * FROM tap_food.menu WHERE menuId = ?";
	private String update="UPDATE tap_food.menu SET restaurantId = ?, itemName = ?, description  = ?, price= ?, isAvailable  = ?, ratings= ? WHERE menuId = ?";
	private String delete="DELETE FROM tap_food.menu WHERE menuId = ?";
	private String selectAll="SELECT * FROM tap_food.menu" ;
				
	private String selectAllMenu="SELECT * FROM tap_food.menu WHERE restaurantId = ?";
	@Override
	public int addMenu(Menu menu) {
		int res=0;
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(insert);){
			pstmt.setInt(1, menu.getRestaurantId());
			pstmt.setString(2, menu.getItemName());
			pstmt.setString(3, menu.getDescription());
			pstmt.setFloat(4, menu.getPrice());
			pstmt.setString(5, menu.getIsAvailable());
			pstmt.setInt(6, menu.getRatings());
			
			res=pstmt.executeUpdate();
			
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public int updateMenu(Menu menu) {
		int res=0;
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(update);){
			pstmt.setInt(1,menu.getRestaurantId() );
			pstmt.setString(2, menu.getItemName());
			pstmt.setString(3, menu.getDescription());
			pstmt.setFloat(4,menu.getPrice());
			pstmt.setString(5,menu.getIsAvailable());
			pstmt.setInt(6,menu.getRatings());
			
			pstmt.setInt(7,menu.getMenuId());
			
			res=pstmt.executeUpdate();
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public int deleteMenu(int id) {
		int res=0;
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(delete);)
		{
			pstmt.setInt(1,id);
			res=pstmt.executeUpdate();
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public Menu getMenu(int id) {
		Menu menu=null;
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(select);){
			pstmt.setInt(1, id);
			
			ResultSet result=pstmt.executeQuery();
			while(result.next())
			{
				int menuId=result.getInt("menuId");
				int resId=result.getInt("restaurantId");
				String itemName=result.getString("itemName");
				String description=result.getString("description");
				float price=result.getFloat("price");
				String isAvailable=result.getString("isAvailable");
				int ratings=result.getInt("ratings");
				menu=new Menu(menuId,resId,itemName,description,price,isAvailable,ratings);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return menu ;
	}

	@Override
	public List<Menu> getAllMenu() {
		Menu menu=null;
		List<Menu> list=new ArrayList<>();
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(selectAll);){
			
			ResultSet result=pstmt.executeQuery();
			while(result.next())
			{
				int menuId=result.getInt("menuId");
				int resId=result.getInt("restaurantId");
				String itemName=result.getString("itemName");
				String description=result.getString("description");
				float price=result.getFloat("price");
				String isAvailable=result.getString("isAvailable");
				int ratings=result.getInt("ratings");
				menu=new Menu(menuId,resId,itemName,description,price,isAvailable,ratings);
				list.add(menu);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	
		return list;
	}

	@Override
	public List<Menu> getAllMenuitems(int id) {
		Menu menu=null;
		List<Menu> list=new ArrayList<Menu>();
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(selectAllMenu);)
		{
			pstmt.setInt(1, id);
			ResultSet result=pstmt.executeQuery();
			while(result.next())
			{
				int menuId=result.getInt("menuId");
				String itemName=result.getString("itemName");
				String description=result.getString("description");
				float price=result.getFloat("price");
				String isAvailable=result.getString("isAvailable");
				int ratings=result.getInt("ratings");
				String imagePath=result.getString("imagePath");
				menu=new Menu(menuId,itemName,description,price,isAvailable,ratings,imagePath);
				list.add(menu);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

}
