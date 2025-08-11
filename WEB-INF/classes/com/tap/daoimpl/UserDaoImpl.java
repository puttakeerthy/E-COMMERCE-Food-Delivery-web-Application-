package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.UserDAO;
import com.tap.model.Role;
import com.tap.model.User;
import com.tap.util.DBConnection;

public class UserDaoImpl implements UserDAO {
	
	static String insert="INSERT INTO tap_food.\"user\" (\r\n" + //
				"    name,\r\n" + //
				"    userName,\r\n" + //
				"    passWord,\r\n" + //
				"    email,\r\n" + //
				"    phoneNumber,\r\n" + //
				"    address,\r\n" + //
				"    role,\r\n" + //
				"    createDate,\r\n" + //
				"    lastLoginDate\r\n" + //
				") VALUES (\r\n" + //
				"    ?,?, ?, ?, ?, ?, ?, ?, ?\r\n" + //
				")";
	static String select="SELECT * FROM tap_food.\"user\" WHERE userId = ?";
	static String update="UPDATE tap_food.\"user\"\r\n" + //
				"SET\r\n" + //
				"    name = ?,\r\n" + //
				"    userName = ?,\r\n" + //
				"    passWord = ?,\r\n" + //
				"    email = ?,\r\n" + //
				"    phoneNumber = ?,\r\n" + //
				"    address = ?\r\n" + //
				"WHERE userId = ?";
	static String selectAll="SELECT * FROM tap_food.\"user\"";
	static String delete="DELETE FROM tap_food.\"user\" WHERE userId = ? ";
	private String SelectWithUser="SELECT * FROM tap_food.\"user\" WHERE userName = ?";
	
	@Override
	public List<User> getAllUsers() {
		User u=null;
		List<User> list=new ArrayList<>();
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(selectAll);)
		{
		  
		  ResultSet res=pstmt.executeQuery();
		  while(res.next())
		  {
			  int Uid=res.getInt("userId");
			  String name=res.getString("name");
			  String userName=res.getString("userName");
			  String passWord=res.getString("passWord");
			  String email=res.getString("email");
			  String phone=res.getString("phoneNumber");
			  String Address=res.getString("address");
			  Role role=Role.valueOf(res.getString("role"));
			  Timestamp time=res.getTimestamp("createDate");
			  Timestamp ltime=res.getTimestamp("lastLoginDate");
			  
			  u=new User(Uid,name,userName,passWord,email,phone,Address,role,time, ltime);
			  list.add(u);
			  
		  }
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		return list;
	}
	
// this method for the adding user into the database
	@Override
	public int addUser(User user) {
		
		int res=0;
		try(Connection con=DBConnection.getConnection();
			PreparedStatement pstmt=con.prepareStatement(insert);) {
			//method in the separate class for the connection  and getting that and storing in to the variable for the use in this class.
			
			
			//set the date from the user class
			//pstmt.setInt(1, user.getUserId());
			pstmt.setString(1, user.getName());
			pstmt.setString(2, user.getUserName());
			pstmt.setString(3, user.getPassWord());
			pstmt.setString(4, user.getEmail());
			pstmt.setString(5, user.getPhoneNumber());
			pstmt.setString(6, user.getAddress());
			pstmt.setString(7, user.getRole().toString());
			pstmt.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
			pstmt.setTimestamp(9, new Timestamp(System.currentTimeMillis()));
			
			//execution
			res = pstmt.executeUpdate();
			
			System.out.println(res+" is effected.");
			
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}

	
	
	@Override
	public void updateUser(User user) {
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(update);){
			pstmt.setString(1,user.getName());
			pstmt.setString(2, user.getUserName());
			pstmt.setString(3, user.getPassWord());
			pstmt.setString(4, user.getEmail());
			pstmt.setString(5, user.getPhoneNumber());
			pstmt.setString(6, user.getAddress());
			pstmt.setInt(7, user.getUserId());
			
			int i=pstmt.executeUpdate();
			System.out.println(i+" is effected");

			
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		
	}

	@Override
	public User getUser(int id) {
		User u=null;
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(select);)
		{
		  pstmt.setInt(1,id);
		  
		  ResultSet res=pstmt.executeQuery();
		  while(res.next())
		  {
			  int Uid=res.getInt("userId");
			  String name=res.getString("name");
			  String userName=res.getString("userName");
			  String passWord=res.getString("passWord");
			  String email=res.getString("email");
			  String phone=res.getString("phoneNumber");
			  String Address=res.getString("address");
			  Role role=Role.valueOf(res.getString("role"));
			  Timestamp time=res.getTimestamp("createDate");
			  Timestamp ltime=res.getTimestamp("lastLoginDate");
			  
			  u=new User(Uid,name,userName,passWord,email,phone,Address,role,time, ltime);
			  
		  }
			
			
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		return u;
	}

	@Override
	public void deleteUser(int id) {
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(delete);){
			pstmt.setInt(1, id);
			int i = pstmt.executeUpdate();
			System.out.println(i+" is effected");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public User getPassWordWithUserName(String userName) {
		User user=null;
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(SelectWithUser);)
		{
			pstmt.setString(1, userName);
			ResultSet result=pstmt.executeQuery();
			while(result.next())
			{
				String passWord=result.getString("passWord");
				int userid=result.getInt("userId");
				String name=result.getString("name");
				String email=result.getString("email");
				String phone=result.getString("phoneNumber");
				String Address=result.getString("address");
				Role role=Role.valueOf(result.getString("role"));
				user=new User(userid,name,userName,passWord,email,phone,Address,role);
			}
				
				
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return user;
	}

}
