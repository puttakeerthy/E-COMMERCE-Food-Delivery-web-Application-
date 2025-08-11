<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page import="java.util.List,com.tap.model.Menu" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>QuickPlate - Menu Items</title>
  <link rel="stylesheet" href="menu.css">
</head>
<body>
  <div class="navbar">
    <div class="logo">Buddy QuickPlate</div>
    <nav>
      <a href="home" class="active">Home</a>
      <a href="OrderHistory">Orders</a>
      <a href="#">Offers</a>
      <a href="cart.jsp">Cart</a>
      <a href="login.html">Login</a>
    </nav>
  </div>
  
  <div class="container">
    <div class="page-header">
      <h1>Menu Items</h1>
      <p>Discover delicious dishes from top restaurants</p>
    </div>
    
    <div class="menu-grid">
      <!-- Menu Item Card 1 -->
      <% List<Menu> allmenu=(List<Menu>)request.getAttribute("allMenuitems");
      	 for(Menu menu:allmenu)
      	 {
      
      %>
      <div class="menu-card">
        <div class="menu-image">
          <img src="<%=menu.getImagePath() %>" alt="Menu Item ">
          <div class="menu-badge">Available <%=menu.getIsAvailable() %></div>
        </div>
        <div class="menu-content">
          <div class="menu-header">
            <h3 class="menu-title"><%=menu.getItemName() %></h3>
            <span class="menu-id"><%=menu.getMenuId() %></span>
          </div>
          <p class="menu-description"><%=menu.getDescription() %></p>
          <div class="menu-meta">
            <div class="menu-rating">
              <span class="star">★</span>
              <span><%=menu.getRatings() %></span>
            </div>
            <div class="menu-price"><%=menu.getPrice() %></div>
          </div>
          <form action="cart">
          		<input type="hidden" name="menuId" value="<%=menu.getMenuId()%>">
          		<input type="hidden" name="quantity" value="1" min="1">
          		<input type="hidden" name="restaurentId" value="<%=menu.getRestaurantId() %>">
          		<input type="hidden" name="action" value="add">
          		<button class="add-to-cart-btn">ADD TO CART</button>
          
          </form>
        </div>
      </div>
      <%}
      	 %>

      
    </div>
  </div>

  <div class="footer">
    <div class="footer-links">
      <a href="#">About Us</a>
      <a href="#">Contact</a>
      <a href="#">Privacy Policy</a>
      <a href="#">Terms</a>
    </div>
    &copy; 2025 Buddy QuickPlate. All rights reserved.
  </div>
</body>
</html>
    