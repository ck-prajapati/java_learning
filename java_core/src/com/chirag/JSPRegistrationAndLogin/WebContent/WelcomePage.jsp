<%@page import="com.chirag.training.chirag.user.User"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>


<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Welcome</title>
<link rel="stylesheet" type="text/css"
	href="${pageContext.request.contextPath}/css/StyleSheet.css" />
</head>
<body>
	<form action="#" method="post">

		<%@ include file="Header.jsp"%>

		<div id="container">

			<%
				String username = request.getParameter("unm");

				HttpSession session3 = request.getSession(false);
				String a = (String) session3.getAttribute("name");
			%>

			<center>
				Welcome
				<%=a%>

			</center>

			<h2 align="right">
				<a href="CartPage.jsp">Cart</a> &nbsp;&nbsp;&nbsp;&nbsp;<a
					href="WishList">WishList</a>&nbsp;&nbsp;&nbsp;&nbsp; <a
					href="LoginPage.jsp">Logout</a><br>
			</h2>
			<br> <br> <select name="product">
				<option value="item1">item1</option>
				<option value="item2">item2</option>
				<option value="item3">item3</option>
				<option value="item4">item4</option>
				<option value="item5">item5</option>
			</select> <input type="submit" value="Add to cart" name="cart"
				onclick="form.action = 'AddCart'; " /> <input type="submit"
				value="Add to Wish list" name="wish"
				onclick="form.action = 'AddWish';" /> <br>
		</div>
		<%@ include file="Footer.jsp"%>

	</form>
</body>
</html>