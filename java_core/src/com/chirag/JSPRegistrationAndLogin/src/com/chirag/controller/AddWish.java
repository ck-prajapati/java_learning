package com.chirag.training.chirag.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class AddWish
 */
@WebServlet("/AddWish")
public class AddWish extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public AddWish() {
		super();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session3 = request.getSession(false);
		String usersession = (String) session3.getAttribute("name");

		String name = request.getParameter("product");

		Cookie ck = new Cookie(usersession, name);
		response.addCookie(ck);

		RequestDispatcher rd = request.getRequestDispatcher("WelcomePage.jsp");
		rd.forward(request, response);
	}
}
