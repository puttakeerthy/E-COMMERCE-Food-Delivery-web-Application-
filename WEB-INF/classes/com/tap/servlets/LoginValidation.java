package com.tap.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.tap.daoimpl.RestaurantDaoImpl;
import com.tap.daoimpl.UserDaoImpl;
import com.tap.model.Restaurant;
import com.tap.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginValidation extends HttpServlet {

	int count=3;
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String username =req.getParameter("username");
		String password =req.getParameter("password");
		PrintWriter out =resp.getWriter();
		resp.setContentType("text/html");
		UserDaoImpl impl=new UserDaoImpl();
		User user=impl.getPassWordWithUserName(username);
		String oldPassWord=null;
		if(user!=null)
		{
		oldPassWord=user.getPassWord();
		}
		
		
		if((user!=null) &&(oldPassWord!=null)) {
		if(password.equals(oldPassWord))
		{
			RestaurantDaoImpl restaurent = new RestaurantDaoImpl();
			List<Restaurant> restaurantList = restaurent.getAllRestaurant();
			
			HttpSession session=req.getSession();
			session.setAttribute("loggedInUser", user);
			session.setAttribute("restaurantList", restaurantList);
			resp.sendRedirect("home");
			
		}
		else if(count>0 || count==0)
		{
			if(count>0)
			{
				String display="Invalid passWord "+count+" attemps only";
				
				req.setAttribute("display", display);
				
			}
			else
			{
				String finaldisplay="Attempts are completed please contact the Admin";
				req.setAttribute("finaldisplay", finaldisplay);
				
			}
			
			
			req.setAttribute("count", count);
			count--;
			
			RequestDispatcher rd=req.getRequestDispatcher("login.jsp");
			rd.include(req,resp);
			
		}
		else {
			RequestDispatcher rd= req.getRequestDispatcher("registration.html");
			rd.forward(req, resp);
		}
		}
//		else if(count==0)
//		{
//			String finaldisplay="Attempts are completed please contact the Admin";
//			RequestDispatcher rd=req.getRequestDispatcher("login.jsp");
//			req.setAttribute("finaldisplay", finaldisplay);
//			req.setAttribute("count", count);
//			rd.include(req,resp);
//			
//			
//		}
		else {
			req.setAttribute("u", user);
			String registerDisplay="New here? Create your username and password to register.";
			req.setAttribute("registerDisplay",registerDisplay);
			RequestDispatcher rd= req.getRequestDispatcher("registration.jsp");
			rd.forward(req, resp);
		}
	}
}
