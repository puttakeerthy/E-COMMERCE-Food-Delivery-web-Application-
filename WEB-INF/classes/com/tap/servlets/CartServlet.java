package com.tap.servlets;

import java.io.IOException;

import com.tap.dao.MenuDAO;
import com.tap.daoimpl.MenuDaoImpl;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/cart")
public class CartServlet  extends HttpServlet{

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//get session from request object and get cart from session.
		HttpSession session=req.getSession();
		Cart cart=(Cart)session.getAttribute("cart");
		
//		String rid = req.getParameter("restaurentId");
//		System.out.println(rid);
	
		
		//get old restaurentId from session.
		//int oldRestaurentId=(Integer)(session.getAttribute("restaurantId"));
		
		//get new restaurentId from request object from the menu.jsp
		int newRestaurentId=(int) (session.getAttribute("restaurantId"));
		//System.out.println(newRestaurentId);
	
		//condition 1
		// if cart is null and items from the different restaurentId we need to create new card 
		// and  add cart to the session along with restaurentId.
		if(cart==null)
		{
			cart=new Cart();
			session.setAttribute("restaurantId", newRestaurentId);
			session.setAttribute("cart", cart);
		}
		
		// checking the action from the menu.jsp and according to that call the methods.
		String action=req.getParameter("action");
		if(action.equals("add"))
		{
			addItemToCart(req,cart);
		}
		else if(action.equals("update"))
		{
			updateItemToCart(req,cart);
		}
		else if(action.equals("delete"))
		{
			deleteItemToCart(req,cart);
		}
		//redirecting to the cart.jsp
		session.setAttribute("cart",cart);
		resp.sendRedirect("cart.jsp");
	}

	

	//delete item form the cart 
	private void deleteItemToCart(HttpServletRequest req, Cart cart) {
		int itemId =Integer.parseInt( req.getParameter("itemId"));
		cart.deleteItemToCard(itemId);
		
	}


	//update the cart item 
	private void updateItemToCart(HttpServletRequest req, Cart cart) {
		int itemId=Integer.parseInt(req.getParameter("itemId"));
		int quantity=Integer.parseInt(req.getParameter("quantity"));
		cart.updateItemToCard(itemId, quantity);
		
	}



	//add item to cart 
	/*
	 * get id and quantity from the request object from the menu.jsp
	 * with help of the id get name and price of the item with help of the MenuDaoImpl (getMenu by id).
	 * then create the cartItem object and set the all values with constructor.
	 * then add the item to the cart.
	 */
	private void addItemToCart(HttpServletRequest req, Cart cart) {
		int itemId=Integer.parseInt(req.getParameter("menuId"));
		int quantity=Integer.parseInt(req.getParameter("quantity"));
		
		MenuDAO menuDaoImpl = new MenuDaoImpl();
		Menu menuItem = menuDaoImpl.getMenu(itemId);
		
		if(menuItem !=null)
		{
			CartItem item=new CartItem(
					menuItem.getMenuId(),
					menuItem.getItemName(),
					quantity,
					menuItem.getPrice(),
					menuItem.getRestaurantId(),
					quantity*menuItem.getPrice()
					);
			cart.addItemToCard(item);
		}
		
		
	}
}
