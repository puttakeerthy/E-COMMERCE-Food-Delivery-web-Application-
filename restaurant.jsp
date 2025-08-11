<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@page import="java.util.List, com.tap.model.Restaurant"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>QuickPlate - Restaurant List</title>
<link rel="stylesheet" href="restaurant.css">
</head>
<body>
	<div class="navbar">
		<div class="logo">Buddy QuickPlate</div>
		<nav>
			<a href="home">Home</a> <a href="OrderHistory">Orders</a><a href="cart.jsp">Cart</a> 
			<a href="login.html">Login</a><a href="updateprofile.jsp">Profile</a>
		</nav>
	</div>
	<div class="container">
		<h2 style="margin-bottom: 1.5rem;">Restaurants Near You</h2>
		<!-- Restaurant Card  -->
		<div class="restaurant-list">
			<% List<Restaurant> allrestaurent=(List<Restaurant>) request.getAttribute("allrestaurent");
     for(Restaurant restaurant : allrestaurent)
     {
 
     %>
			<a href="menu?restaurantId=<%=restaurant.getRestaurentId()%>"
				style="text-decoration: none;">

				<div class="card">
					<img src="<%=restaurant.getImagePath() %>" alt="Restaurant Images">
					<div class="card-content">
						<div class="card-title"><%=restaurant.getName() %></div>
						<div class="card-address"><%=restaurant.getAddress() %></div>
						<div class="card-cuisine"><%=restaurant.getCuisineType() %></div>
						<div class="card-meta-row">
							<div class="card-eta">
								ETA:
								<%=restaurant.getDeliveryTime() %></div>
							<div class="card-rating">
								<span class="star">★</span><%=restaurant.getRating() %></div>
						</div>
					</div>
					<div class="card-status">
						Active: <%=restaurant.getIsActive() %></div>
				</div>


			</a>



			<%
     }
      
      %>
		</div>

	</div>


	<div class="footer">
		<div class="footer-links">
			<a href="#">About Us</a> <a href="#">Contact</a> <a href="#">Privacy
				Policy</a> <a href="#">Terms</a>
		</div>
		&copy; 2025 Buddy QuickPlate. All rights reserved.
	</div>
</body>
</html>