package com.tap.servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.tap.model.Menu;
import com.tap.util.DBConnection;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/HistoryDetails")
public class HistoryDetails extends HttpServlet {
	
	private static final String menu_DetailsBy_OrderHistory="SELECT * FROM tap_food.menu\r\n" + //
				"WHERE menuId IN (\r\n" + //
				"    SELECT menuId\r\n" + //
				"    FROM tap_food.orderhistory oh\r\n" + //
				"    INNER JOIN tap_food.orderitem oi ON oh.orderId = oi.orderId\r\n" + //
				"    WHERE oh.orderHistoryId = ?\r\n" + //
				")";
	private static ResultSet resultSet;

	public static ArrayList<Menu> menuDetailsFromOrderHistory(int orderHistoryId)
	{
		Menu menu=null;
		ArrayList<Menu> listOfMenu=new ArrayList<>();
		try(Connection con=DBConnection.getConnection();
			PreparedStatement	pstmt = con.prepareStatement(menu_DetailsBy_OrderHistory);	) {
			
			pstmt.setInt(1,orderHistoryId);
			resultSet = pstmt.executeQuery();

			while (resultSet.next()) {
				menu=new Menu(resultSet.getString("itemName"), resultSet.getFloat("price"));
				

				listOfMenu.add(menu);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return listOfMenu;
	}
	
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int orderHistoryId = Integer.parseInt(req.getParameter("orderHistoryId"));
		ArrayList<Menu> menulist = menuDetailsFromOrderHistory(orderHistoryId);
		req.setAttribute("menulist", menulist);

		RequestDispatcher rd = req.getRequestDispatcher("History.jsp");
		rd.forward(req, resp);
	}
	
}

