<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page import="com.chirag.training.chirag.controller.AddCart"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

	<%
		HttpSession session3 = request.getSession(false);
		String a = (String) session3.getAttribute("name");
	%>

	<center>
		Welcome
		<%=a%>

	</center>

	<hr>
	<h3>Your items</h3>

	<p>Using Session Through</p>
	<%
		HttpSession sessioncart = request.getSession(false);
		String se = (String) session3.getAttribute(a);
		System.out.println(se);
	%>
	<p><%=se%></p>


</body>
</html>