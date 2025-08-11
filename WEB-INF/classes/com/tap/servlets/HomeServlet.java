package com.tap.servlets;

import java.io.IOException;
//import java.sql.SQLException;
import java.util.List;

import com.tap.dao.RestaurantDAO;
import com.tap.daoimpl.RestaurantDaoImpl;
import com.tap.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/home")
public class HomeServlet extends HttpServlet{

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		
			RestaurantDAO restaurentDaoImpl = new RestaurantDaoImpl();
			List<Restaurant> allrestaurent=(List<Restaurant>)restaurentDaoImpl.getAllRestaurant();
			
			HttpSession session = req.getSession();
			req.setAttribute("allrestaurent", allrestaurent);
			
			session.setAttribute("allrestaurent", allrestaurent);
			
			
			RequestDispatcher rd = req.getRequestDispatcher("restaurant.jsp");
			rd.forward(req, resp);
		
}
}
