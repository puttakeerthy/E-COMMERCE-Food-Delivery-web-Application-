package com.tap.servlets;

import java.io.IOException;
import java.util.List;

import com.tap.daoimpl.MenuDaoImpl;
import com.tap.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/menu")
public class MenuServlet  extends HttpServlet{

	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int restId=Integer.parseInt(req.getParameter("restaurantId"));
		
		System.out.println(restId);
		MenuDaoImpl impl = new MenuDaoImpl();
		
		
		List<Menu> allMenuitems = impl.getAllMenuitems(restId);
		req.setAttribute("allMenuitems", allMenuitems);
		
		HttpSession session=req.getSession();
		session.setAttribute("allMenuitems",allMenuitems);
		session.setAttribute("restaurantId", restId);
		
		RequestDispatcher rd=req.getRequestDispatcher("menu.jsp");
		rd.forward(req, resp);
	}
}
