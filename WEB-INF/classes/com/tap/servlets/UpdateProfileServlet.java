package com.tap.servlets;

import java.io.IOException;

import com.tap.dao.UserDAO;
import com.tap.daoimpl.UserDaoImpl;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/UpdateProfileServlet")
public class UpdateProfileServlet extends HttpServlet{

	 @Override
	    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	        HttpSession session = request.getSession();
	        User loggedInUser = (User) session.getAttribute("loggedInUser");

	        if (loggedInUser != null) {
	            String newName = request.getParameter("name");
	            String newEmail = request.getParameter("email");
	            String newPassword = request.getParameter("password");
	            String newAddress = request.getParameter("address");
	            String newPhone = request.getParameter("phone");

	            loggedInUser.setUserName(newName);
	            loggedInUser.setEmail(newEmail);
	            loggedInUser.setPassWord(newPassword);
	            loggedInUser.setAddress(newAddress);
	            loggedInUser.setPhoneNumber(newPhone);

	            UserDAO userDAO = new UserDaoImpl();
	            userDAO.updateUser(loggedInUser);

	            session.setAttribute("loggedInUser", loggedInUser);
	            response.sendRedirect("home"); 
	        } else {
	            response.sendRedirect("login.html"); 
	        }
	    }
}
