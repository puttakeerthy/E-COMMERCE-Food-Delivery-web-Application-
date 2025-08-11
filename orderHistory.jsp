<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List , java.util.ArrayList,com.tap.model.OrderHistory,com.tap.model.Menu" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>History</title>
<meta charset="UTF-8">
    <title>Order History | Buddy QuickPlate</title>
    <link href='https://unpkg.com/boxicons@2.1.4/css/boxicons.min.css' rel='stylesheet'>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap" rel="stylesheet">
      	 <link rel="icon" href="Images/Logo Icon.png">
      	 <link rel="stylesheet" href="orderHistory.css">
      	 

    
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
                <a href="home"><i class='bx bx-home'></i> Home</a>
                <a href="cart.jsp"><i class='bx bx-cart'></i> Cart</a>
                <a href="updateprofile.jsp"><i class='bx bx-user'></i> Profile</a>
                <a href="#" onclick="return confirmLogout()"><i class='bx bx-log-out'></i> Log Out</a>
            </div>
        </div>
    </header>

    <div class="container">
        <% 
            List<OrderHistory> orderHistoryList = (List<OrderHistory>) request.getAttribute("orderHistoryList");
            if (orderHistoryList != null && !orderHistoryList.isEmpty()) {
                for (OrderHistory orderHistory : orderHistoryList) {
                    String statusClass = "";
                    if (orderHistory.getStatus().equalsIgnoreCase("delivered")) {
                        statusClass = "status-delivered";
                    } else if (orderHistory.getStatus().equalsIgnoreCase("pending")) {
                        statusClass = "status-pending";
                    } else if (orderHistory.getStatus().equalsIgnoreCase("cancelled")) {
                        statusClass = "status-cancelled";
                    }
        %>
            <div class="order-card">
                <div class="order-header">
                    <div class="order-id">Order #<%= orderHistory.getOrderId() %></div>
                    <div class="order-date"><i class='bx bx-calendar'></i> <%= orderHistory.getOrderDate() %></div>
                </div>
                
                <div class="order-details">
                    <div class="detail-item">
                        <span class="detail-label">Order History ID</span>
                        <span class="detail-value"><%= orderHistory.getOrderHistoryId() %></span>
                    </div>
                    
                    <div class="detail-item">
                        <span class="detail-label">User ID</span>
                        <span class="detail-value"><%= orderHistory.getUserId() %></span>
                    </div>
                    
                    <div class="detail-item">
                        <span class="detail-label">Status</span>
                        <span class="detail-value status-badge <%= statusClass %>"><%= orderHistory.getStatus() %></span>
                    </div>
                </div>
                
                <div class="order-total">
                    Total Amount: <span>₹<%= orderHistory.getTotalAmount() %></span>
                </div>
                
                <a href="HistoryDetails?orderHistoryId=<%= orderHistory.getOrderHistoryId()  %>" class="view-details-btn">
                    View Details <i class='bx bx-chevron-right'></i>
                </a>
                <div style="clear: both;"></div>
            </div>
        <%
                }
            } else {
        %>
            <div class="empty-state">
                <i class='bx bx-package'></i>
                <h3>No Order History Available</h3>
                <p>You haven't placed any orders yet. Start exploring our delicious menu!</p>
                <a href="home" class="explore-btn">Explore Restaurants</a>
            </div>
        <%
            }
        %>
    </div>

    <footer>
        <p>&copy; 2025  Buddy QuickPlate. All rights reserved.</p>
    </footer>
</body>

</html>