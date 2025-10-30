<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Registration Page</title>
<link rel="stylesheet" type="text/css"
	href="${pageContext.request.contextPath}/css/StyleSheet.css" />
<script src="${pageContext.request.contextPath}/js/RegValidation.js"></script>
</head>
<body>
	<%@ include file="Header.jsp"%>
	<a href="LoginPage.jsp">Login</a>
	<hr>

	<form name="registrationform" method="Post" action="MyServlet"
		onsubmit="return regValidation();" id="form1">

		<table>
			<tr>
				<td colspan="2" id="title">Registration Page</td>

			</tr>
			<tr>
				<td>FirstName</td>
				<td><input type="text" name="fname" id="t1" /></td>
			</tr>
			<tr>
				<td>Last Name</td>
				<td><input type="text" name="lname" id="t1" /></td>
			</tr>

			<tr>
				<td>Address</td>
				<td><textarea style="overflow: auto" rows="5" maxlength="120"
						name="address" id="t1"></textarea></td>
			</tr>

			<tr>
				<td>Contact NO</td>
				<td><input type="text" name="contact_no" id="t1" /></td>
			</tr>

			<tr>
				<td>Email</td>
				<td><input type="text" name="email" id="t1" /></td>
			</tr>
			<tr>
				<td>UserName</td>
				<td><input type="text" name="uname" id="t1" /></td>
			</tr>
			<tr>
				<td>Password</td>
				<td><input type="password" name="pwd" id="t1" /></td>
			</tr>
			<tr>
				<td>re-confirmed Password</td>
				<td><input type="password" name="repwd" id="t1" /></td>
			</tr>

			<tr>
				<td colspan="2" id="title"><input type="submit" name="Register"
					value="Register"> <input type="reset" name="reset"
					value="Reset"></td>

			</tr>

		</table>
	</form>
	<%@ include file="Footer.jsp"%>
</body>
</html>