<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
<link rel="stylesheet" type="text/css"
	href="${pageContext.request.contextPath}/css/StyleSheet.css" />
</head>
<body>
	<%@ include file="Header.jsp"%>

	<div id="form1">
		<%
			String fname = request.getParameter("fname");
			String lname = request.getParameter("lname");
			String address = request.getParameter("address");
			String cont = request.getParameter("contact_no");
			String email = request.getParameter("email");
			String uname = request.getParameter("uname");
			String pwd = request.getParameter("pwd");
		%>

		<table>
			<tr>
				<td>First Name:</td>
				<td><%=fname%></td>
			</tr>

			<tr>
				<td>Last Name:</td>
				<td><%=lname%></td>
			</tr>

			<tr>
				<td>Address:</td>
				<td><%=address%></td>
			</tr>

			<tr>
				<td>Contact No:</td>
				<td><%=cont%></td>
			</tr>

			<tr>
				<td>Email ID:</td>
				<td><%=email%></td>
			</tr>

			<tr>
				<td>Your Login ID and Password :</td>
				<td>UserName :</td>
				<td><%=uname%></td>
				<td>Password :</td>
				<td><%=pwd%></td>
			</tr>


		</table>

		<a href="LoginPage.jsp">Login Here!</a>
		<%@ include file="Footer.jsp"%>

	</div>
</body>
</html>