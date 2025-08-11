<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList,com.tap.model.Menu"%>
<% ArrayList<Menu> menuList =(ArrayList<Menu>)request.getAttribute("menulist"); %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order History | Buddy QuickPlate</title>
<link rel="stylesheet" href="History.css">


<script>
        function confirmLogout() {
            if (confirm("Are you sure you want to logout?")) {
                window.location.href = "LogoutServlet";
                return true;
            }
            return false;
        }
    </script>
</head>
<body>
	<header>
		<div class="header-container">
			<h1>Your Order History</h1>
			<div class="nav-links">
				<a href="home"><i class='bx bx-home'></i> Home</a> <a
					href="cart.jsp"><i class='bx bx-cart'></i> Cart</a>
				<a
					href="updateprofile.jsp"><i class='bx bx-user'></i> Profile</a> <a
					href="#" onclick="return confirmLogout()"><i
					class='bx bx-log-out'></i> Log Out</a>
			</div>
		</div>
	</header>
	<%for(Menu m :menuList) 
	{%>
	<div class="container">
		<div class="order-card">
			<div class="order-details">
				<div class="detail-item">
					<span class="detail-label">Item Name</span> <span
						class="detail-value"><%= m.getItemName() %></span>
				</div>
				<div class="detail-item">
					<span class="detail-label">Price</span> <span class="detail-value"><%= m.getPrice() %></span>
				</div>

			</div>
		</div>
	</div>
	<%} %>
	<footer>
		<p>&copy; 2025 Buddy QuickPlate. All rights reserved.</p>
	</footer>
</body>
</html>