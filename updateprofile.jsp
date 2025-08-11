<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page import="com.tap.model.User" %>
    <%
    User user = (User) session.getAttribute("loggedInUser");

    if (user != null) {
        String username = user.getUserName();
        String email = user.getEmail();
        String password = user.getPassWord();
        String address = user.getAddress();
        String phone = user.getPhoneNumber();
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Profile</title>
<meta charset="UTF-8">
    <title>Update Profile | FoodieHub</title>
    <link href='https://unpkg.com/boxicons@2.1.4/css/boxicons.min.css' rel='stylesheet'>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap" rel="stylesheet">
      	<link rel="icon" href="Images/Logo Icon.png">
      	<link rel="stylesheet" href="updateProfile.css">
    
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
            <h1>Update Your Profile</h1>
            <div class="nav-links">
                <a href="home"><i class='bx bx-home'></i> Home</a>
                <a href="cart.jsp"><i class='bx bx-cart'></i> Cart</a>
                <a href="OrderHistory"><i class='bx bx-history'></i> Order History</a>
                <a href="updateprofile.jsp"><i class='bx bx-user'></i> Profile</a>
                <a href="LogoutServlet"><i class='bx bx-log-out'></i> Log Out</a>
            </div>
        </div>
    </header>

    <div class="main-container">
        <div class="profile-card">
            <div class="profile-header">
                <div class="user-avatar">
                    <%= username.substring(0, 1).toUpperCase() %>
                </div>
                <h2>Profile Settings</h2>
                <p>Update your personal information below</p>
            </div>
            
            <form action="UpdateProfileServlet" method="post">
                <div class="form-group">
                    <label for="name">Full Name</label>
                    <input type="text" class="form-control" id="name" name="name" value="<%= username %>" required>
                </div>
                
                <div class="form-group">
                    <label for="email">Email Address</label>
                    <input type="email" class="form-control" id="email" name="email" value="<%= email %>" required>
                </div>
                
                <div class="form-group">
                    <label for="password">Password</label>
                    <input type="password" class="form-control" id="password" name="password" value="<%= password %>" required>
                </div>
                
                <div class="form-group">
                    <label for="address">Delivery Address</label>
                    <input type="text" class="form-control" id="address" name="address" value="<%= address %>" required>
                </div>
                
                <div class="form-group">
                    <label for="phone">Phone Number</label>
                    <input type="text" class="form-control" id="phone" name="phone" value="<%=phone %>" required>
                </div>
                
                <button type="submit" class="btn">
                    Update Profile <i class='bx bx-edit-alt'></i>
                </button>
            </form>
        </div>
    </div>

    <footer>
        <p>&copy; 2025 Buddy QuickPlate. All rights reserved.</p>
    </footer>

</body>
</html>
<%
    } else {
        response.sendRedirect("login.html");
    }
%>