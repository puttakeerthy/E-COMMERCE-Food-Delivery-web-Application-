<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page
	import="com.tap.model.Cart,com.tap.model.CartItem,java.util.Map"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>CheckOut</title>

<link rel="stylesheet" href="checkout.css">
<link
	href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&display=swap"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://unpkg.com/boxicons/css/boxicons.min.css">
<link rel="icon" href="Images/Logo Icon.png">
</head>
<body>
	<div class="container">
		<div class="header">
			<h1>Checkout</h1>
		</div>

		<% 
            Cart cart = (Cart) session.getAttribute("cart");
            if (cart == null) {
                cart = new Cart();
                session.setAttribute("cart", cart);
            }
            Map<Integer, CartItem> items = cart.getItems();
            double total = 0.0;
        %>

		<% if (items.isEmpty()) { %>
		<div class="empty-cart">
			<div class="empty-cart-icon">
				<i class='bx bx-cart'></i>
			</div>
			<h2>Your cart is empty</h2>
			<p>Add some delicious items to your cart to proceed with checkout</p>
			<a href="home" class="btn btn-primary"> <i
				class='bx bx-restaurant'></i> Browse Restaurant
			</a>
		</div>
		<% } else { %>
		<div class="checkout-layout">
			<!-- Checkout Form -->
			<div class="checkout-form">
				<form action="confirmOrder">
					<!-- Delivery Address Section -->
					<div class="form-section">
						<h3>
							<i class='bx bx-map'></i> Delivery Address
						</h3>
						<div class="form-group">
							<label for="address">Enter your delivery address</label> <input
								type="text" id="address" name="address"
								placeholder="House/Flat no., Building, Street, Area" required>
						</div>
					</div>

					<!-- Payment Method Section -->
					<div class="form-section">
						<h3>
							<i class='bx bx-credit-card'></i> Payment Method
						</h3>
						<div class="form-group">
							<select id="paymentMethod" name="paymentMethod" required>
								<option value="" disabled selected>Choose payment
									method</option>
								<option value="cod">Cash on Delivery</option>
								<option value="upi">UPI (PhonePe, GPay, Paytm)</option>
								<option value="card">Credit/Debit Card</option>
							</select>
						</div>
					</div>

					<!-- Action Buttons -->
					<div class="button-container">
						<button type="submit" class="btn btn-primary">
							<i class='bx bx-check-circle'></i> Place Order
						</button>
					</div>
				</form>

				<form action="cart.jsp" method="get">
					<button type="submit" class="btn btn-secondary">
						<i class='bx bx-arrow-back'></i> Back to Cart
					</button>
				</form>
			</div>

			<!-- Order Summary -->
			<div class="order-summary">
				<h2>
					<i class='bx bx-receipt'></i> Order Summary
				</h2>

				<div class="order-items">
					<% 
                            for (CartItem item : items.values()) { 
                            total=cart.getTotalPrice();
                              
                        %>
					<div class="order-item">
						<div class="item-details">
							<div class="item-name"><%= item.getName() %></div>
							<div class="item-meta">
								<span>Qty: <%= item.getQuantity() %></span> <span>$<%= String.format("%.2f", item.getPrice()) %>
									each
								</span>
							</div>
						</div>
						<div class="item-price">
							$<%= String.format("%.2f", item.getTotalPrice()) %></div>
					</div>
					<% } %>
				</div>

				<div class="bill-details">
					<div class="bill-row">
						<span class="label">Item Total</span> <span class="amount">$<%= String.format("%.2f", total ) %></span>
					</div>
					<div class="bill-row">
						<span class="label">Delivery Fee</span> <span class="amount">$2.99</span>
					</div>
					<div class="bill-row">
						<span class="label">Taxes & Charges</span> <span class="amount">$<%= String.format("%.2f", total * 0.08) %></span>
					</div>
					<div class="bill-row total">
						<span class="label">Total Amount</span> <span class="amount">$<%= String.format("%.2f", total + 2.99 + (total * 0.08)) %></span>
					</div>
				</div>
			</div>
		</div>
		<% } %>

		<footer>
			<p>&copy; 2025 Buddy QuickPlate. All rights reserved.</p>
		</footer>
	</div>

</body>
</html>