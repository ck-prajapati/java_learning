<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page import="com.chirag.training.chirag.controller.AddWish"%>
<%@ page import="com.chirag.training.chirag.controller.WishList"%>


<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>


	<center>
		<p>Welcome :</p>
		<%
			out.print(request.getAttribute("username"));
		%>

	</center>

	<hr>
	<h3>Your items</h3>

	<p>Using cookie Through</p>


	<%
		//PrintWriter out = response.getWriter();
		out.print("<p>" + request.getAttribute("wish") + "</p>");
	%>

</body>
</html>