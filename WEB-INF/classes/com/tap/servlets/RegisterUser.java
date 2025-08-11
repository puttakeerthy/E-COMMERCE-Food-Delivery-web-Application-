package com.tap.servlets;

import java.io.IOException;

import com.tap.daoimpl.UserDaoImpl;
import com.tap.model.Role;
import com.tap.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterUser extends HttpServlet{

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		String name=req.getParameter("name");
		String userName=req.getParameter("userName");
		String passWord=req.getParameter("passWord");
		String email=req.getParameter("email");
		String phoneNumber=req.getParameter("phoneNumber");
		String address=req.getParameter("address");
		String tempRole=req.getParameter("role");
		
		 Role role=null;
		if (tempRole != null && !tempRole.isEmpty()) {
	        
	         try {
	            role = Role.valueOf(tempRole.toUpperCase());
	         } catch (IllegalArgumentException var17) {
	            var17.printStackTrace();
	            resp.sendRedirect("registration.html");
	            return;
	         }

		}
		
		User user=new User(name,userName,passWord,email,phoneNumber,address,role);
		UserDaoImpl impl = new UserDaoImpl();
		int res=impl.addUser(user);
		
		
		
		//PrintWriter out=resp.getWriter();
		if(res==1)
		{
			System.out.println("Hi, "+name+" Registration is Successful");
		}
		else
		{
			System.out.println("Hi, "+name+" Registration is Failed");
		}
		
		
		
		RequestDispatcher rd = req.getRequestDispatcher("login.html");
		rd.forward(req, resp);
		
	}
}
