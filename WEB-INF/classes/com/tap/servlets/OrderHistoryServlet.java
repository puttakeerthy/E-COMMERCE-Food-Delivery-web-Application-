package com.tap.servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderHistoryDAO;
import com.tap.daoimpl.OrderHistoryDaoImpl;
import com.tap.model.Menu;
import com.tap.model.OrderHistory;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/OrderHistory")
public class OrderHistoryServlet  extends HttpServlet{

	 private static final long serialVersionUID = 1L;
	    private OrderHistoryDAO orderHistoryDAO;

	    @Override
	    public void init() throws ServletException {
	        orderHistoryDAO = new OrderHistoryDaoImpl();
	    }

	    @Override
	    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	        HttpSession session = req.getSession(false);

	        if (session == null) {
	            resp.sendRedirect("login.html");
	            return;
	        }

	        User user = (User) session.getAttribute("loggedInUser");
	        if (user == null) {
	            resp.sendRedirect("login.html");
	            return;
	        }

	        int userId = user.getUserId();
	        //ArrayList<ArrayList<Menu>> nestestedList=new ArrayList<>();
	        List<OrderHistory> orderHistoryList = orderHistoryDAO.getOrderHistoriesByUserId(userId);
	        
	        
	        req.setAttribute("orderHistoryList", orderHistoryList);
	        req.getRequestDispatcher("orderHistory.jsp").forward(req, resp);

}
}
