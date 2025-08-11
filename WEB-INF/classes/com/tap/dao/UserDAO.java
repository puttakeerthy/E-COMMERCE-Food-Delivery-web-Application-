package com.tap.dao;

import java.util.List;

import com.tap.model.User;

public interface UserDAO {

	List<User> getAllUsers();
	
	int addUser(User user);
	
	void updateUser(User user);
	
	User getUser(int id);
	
	void deleteUser(int id);
	
	User getPassWordWithUserName(String userName);
	
	
}
