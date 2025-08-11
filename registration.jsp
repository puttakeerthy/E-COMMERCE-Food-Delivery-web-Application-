<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.tap.model.User" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration form</title>
<link rel="stylesheet" href="registration.css">
</head>
<body>
<% String reqdis=(String)request.getAttribute("registerDisplay");
User user=(User)request.getAttribute("u");
%>
<div id="register">
		<form action="callingRegisterUser">
		<% if(user==null)
			{%>
			<p><%=reqdis %></p>
			<% } %>
			<div class="content">
				<fieldSet>
					<legend>Registration form</legend>
					<table>
						<tr>
							<td><label for="name">Name</label></td>
							<td><input type="text" name="name" id="name"
								placeholder="Name" required><br>
							<br></td>
						</tr>

						<tr>
							<td><label for="userName">UserName</label></td>
							<td><input type="text" name="userName" id="userName"
								placeholder="userName" required><br>
							<br></td>
						</tr>

						<tr>
							<td><label for="passWord">PassWord</label></td>
							<td><input type="password" name="passWord" id="passWord"
								placeholder="passWord" required><br>
							<br></td>
						</tr>

						<tr>
							<td><label for="email">Email</label></td>
							<td><input type="email" name="email" id="email"
								placeholder="name@gmail.com" required><br>
							<br></td>
						</tr>

						<tr>
							<td><label for="phoneNumber">Phone Number</label></td>
							<td><input type="number" name="phoneNumber" id="phoneNumber"
								placeholder="987654321" required><br>
							<br></td>
						</tr>

						<tr>
							<td><label for="address">Address</label></td>
							<td><input type="text" name="address" id="address"
								placeholder="residence address" required><br>
							<br></td>
						</tr>

						<tr>
							<td><label for="role">Role</label></td>
							<td>
								<select id="role" name="role" required>
									<option value="customer">Customer</option>
									<option value="delivery partner">Delivery Partner</option>
									<option value="admin">Admin</option>
									<option value="super Admin">Super Admin</option>
								</select>
							</td>
						</tr>

						<tr>
							<td><input id="button" type="submit" value="Register"></td>
							<td><input type="reset" value="Reset" id="button"></td>
						</tr>

					</table>
				</fieldSet>
				<div class="login-link">
					Already have an account? <a href="login.html">Login</a>
				</div>
			</div>
		</form>
	</div>


</body>
</html>