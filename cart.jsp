<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@page import="com.tap.model.Cart,com.tap.model.CartItem"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>your cart</title>
<link rel="stylesheet" href="cart.css">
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
	<div class="navbar">
		<div class="logo">Buddy QuickPlate</div>
		<nav>
			<a href="home" class="active">Home</a> <a href="OrderHistory">Orders</a> <a
				href="updateprofile.jsp">Profile</a><a href="#" onclick="return confirmLogout()">Logout</a>
		</nav>
	</div>

	<h1>Your Cart</h1>
	<div class="cart-container">
		<%
		Cart cart = (Cart) session.getAttribute("cart");
		Integer restaurantId = (Integer) session.getAttribute("restaurantId");

		if (cart != null && !cart.getItems().isEmpty()) {
			for (CartItem item : cart.getItems().values()) {
		%>
		<div class="cart-item">
			<div class="cart-item-details">

				<h3 class="item-name"><%=item.getName()%></h3>
				<p class="item-price">
					Price:
					<%=item.getPrice()%></p>
				<p class="item-total">
					Total:
					<%=String.format("%.2f", item.getTotalPrice()) %></p>

				<div class="quantity-control"></div>
				<form action="cart" method="post" style="display: inline;">
					<input type="hidden" name="itemId" value="<%=item.getId()%>">
					<input type="hidden" name="action" value="update"> <input
						type="hidden" name="quantity" value="<%=item.getQuantity() + 1%>">
					<button class="quantity-btn">+</button>
				</form>
				<p><%=item.getQuantity()%></p>
				<form action="cart" method="post" style="display:inline;">
					<input type="hidden" name="itemId" value="<%=item.getId()%>">
					<input type="hidden" name="action" value="update"> <input
						type="hidden" name="quantity" value="<%=item.getQuantity() - 1%>">
					<button class="quantity-btn">-
					</button>
				</form>
			</div>
			<form action="cart" method="post">
				<input type="hidden" name="itemId" value="<%=item.getId()%>">
				<input type="hidden" name="restaurentId"
					value="<%=session.getAttribute("restaurantId")%>"> <input
					type="hidden" name="action" value="delete">
				<button class="remove-btn">Remove</button>
			</form>
		</div>
		<%
		}
		%>
	<div class="total">
		Grand total:<%=String.format("%.2f", cart.getTotalPrice())%></div>
	<div class="add-more-item">
		<a href="menu?restaurantId=<%=session.getAttribute("restaurantId")%>"
			class="btn-add-more-items"> Add More Items</a>
	</div>
	<%
	} else {
	%>
	<div class="empty-cart">
		<p style="text-align: center; color: black;">Your cart is empty.</p>
		<p>You can go to home page to view more restaurants</p>
		<div class="add-more-items">
			<form action="home" style="display: inline;">
				<button type="submit" class="browse-menu-btn">See
					restaurants near you</button>
			</form>
		</div>
	</div>

	<%
	}
	%>

	<%
	if (session.getAttribute("cart") != null) {
	%>
	<form action="checkout.jsp" method="post">
		<input type="submit" value="Proceed to checkout"
			class="btn proceed-to-checkout-btn">
	</form>
	<%
	}
	%>
	<div class="footer">
		<div class="footer-links">
			<a href="#">About Us</a> <a href="#">Contact</a> <a href="#">Privacy
				Policy</a> <a href="#">Terms</a>
		</div>
		&copy; 2025 Buddy QuickPlate. All rights reserved.
	</div>


</body>
</html>