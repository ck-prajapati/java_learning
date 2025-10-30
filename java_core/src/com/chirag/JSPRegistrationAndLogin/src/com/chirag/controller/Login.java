package com.chirag.training.chirag.controller;

import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.chirag.training.chirag.dao.UserDAOImpl;
import com.chirag.training.chirag.service.UserService;
import com.chirag.training.chirag.service.UserServiceImpl;
import com.chirag.training.chirag.user.User;

/**
 * Servlet implementation class Login
 */
// @WebServlet("/Login")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public Login() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// request.getRequestDispatcher("${pageContext.request.contextPath}/WebContent/View/LoginPage.jsp")
		// .forward(request, response);

	}

	public static String encrypt(String str) {
		if (str == null || str.length() == 0) {
			throw new IllegalArgumentException("String to encrypt cannot be null or zero length");
		}

		StringBuffer hexString = new StringBuffer();

		try {
			MessageDigest md = MessageDigest.getInstance("MD5");
			md.update(str.getBytes());
			byte[] hash = md.digest();

			for (int i = 0; i < hash.length; i++) {
				if ((0xff & hash[i]) < 0x10) {
					hexString.append("0" + Integer.toHexString((0xFF & hash[i])));
				} else {
					hexString.append(Integer.toHexString(0xFF & hash[i]));
				}
			}
		} catch (NoSuchAlgorithmException e) {

		}

		return hexString.toString();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String username = request.getParameter("unm");
		String password = request.getParameter("pwd");
		response.setContentType("text/html");

		User check;
		UserService userService = new UserServiceImpl();
		UserDAOImpl userdao = new UserDAOImpl(null);

		User user = new User();

		user.setUserName(username);
		user.setPass(encrypt(password));
		String query = null;
		try {
//			query = userService.userValidate(user);
			query = userdao.userValidate(user);
		} catch (SQLException e) {

			e.printStackTrace();
		}
		check = userService.save(user, query);

		if (check != null) {

			HttpSession session = request.getSession();
			session.setAttribute("name", username);

			RequestDispatcher rd = request.getRequestDispatcher("WelcomePage.jsp");
			rd.forward(request, response);

		} else {
			response.sendRedirect("LoginPage.jsp");
		}
	}
}
