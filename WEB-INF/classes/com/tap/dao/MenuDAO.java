package com.tap.dao;

import java.util.List;

import com.tap.model.Menu;

public interface MenuDAO {

	int addMenu(Menu menu);
	
	int updateMenu(Menu menu);
	
	int deleteMenu(int id);
	
	Menu getMenu(int id);
	
	List<Menu> getAllMenuitems(int id);
	
	List<Menu> getAllMenu();
}
