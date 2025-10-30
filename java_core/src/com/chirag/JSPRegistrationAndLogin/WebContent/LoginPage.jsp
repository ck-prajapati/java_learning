<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page import="com.chirag.training.chirag.controller.Login"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Login Page</title>
<link rel="stylesheet" type="text/css"
	href="${pageContext.request.contextPath}/css/StyleSheet.css" />
<script src="${pageContext.request.contextPath}/js/validation.js"></script>
</head>

<%@ include file="Header.jsp"%>

<form name="loginform" method="post" action="Login"
	onsubmit="return myFill();" id="form1">
	<%
		session.invalidate();
	%>
	<table>
		<tr>
			<td colspan="2" id="title">Login Page</td>

		</tr>
		<tr>
			<td>User Name</td>
			<td><input type="text" name="unm" id="t1" value="" /></td>
		</tr>
		<tr>
			<td>Password</td>
			<td><input type="password" name="pwd" id="t1" value="" /></td>
		</tr>
		<tr>
			<td colspan="2" id="title"><input type="submit" name="login"
				value="login" /> <input type="reset" name="reset" value="Reset"></td>

		</tr>
		<tr>
			<td colspan="2"><a href="RegistrationPage.jsp">New User</a></td>

		</tr>
	</table>
</form>
<%@ include file="Footer.jsp"%>
</body>
</html>