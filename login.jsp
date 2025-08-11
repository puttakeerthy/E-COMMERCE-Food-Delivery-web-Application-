<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login page</title>
<link rel="stylesheet" href="login.css">
</head>
<body>
<% String str=(String)request.getAttribute("display");
String finalstr=(String)request.getAttribute("finaldisplay");
int count=(Integer)request.getAttribute("count");
%>
 
	<div id="login">
		<form action="callingloginServlet" method="post">
			<div class="content">
			<%if (count>0)
				{%>
			<p><%=str %></p>
			<%} %>
			<%if(count==0){ %>
			<p><%=finalstr %></p>
			<%} %>
				<fieldset>
					<legend>Login</legend>
					<table>

						<tr>
							<td><label for="user">userName</label></td>
							<td><input type="text" id="user" name="username"
								placeholder="username" required></td>
						</tr>
						<tr>
							<td><label for="password">passWord</label></td>
							<td><input type="password" id="password" name="password"
								placeholder="password" required></td>
						</tr>
						<tr>
							<td><input type="submit" id="button"></td>
							<td><input type="reset" id="button"></td>
						</tr>
						<div class="footer-links">
							<p>
								New here? <a href="registration.html">Create an account</a>
							</p>
						</div>
					</table>
				</fieldset>
			</div>
		</form>
	</div>
</body>
</html>