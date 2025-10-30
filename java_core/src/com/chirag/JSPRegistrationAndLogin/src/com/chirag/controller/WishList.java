package com.chirag.training.chirag.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class WishList
 */
@WebServlet("/WishList")
public class WishList extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public WishList() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		HttpSession session3 = request.getSession(false);
		String username = (String) session3.getAttribute("name");
		request.setAttribute("username", username);
		Cookie ck[] = request.getCookies();

		if (ck != null) {

			for (int i = 0; i < ck.length; i++) {

				String name = ck[i].getValue();

				System.out.println(name);

				if (!name.equals("") || name != null) {

					if (ck[i].getName().equals(username)) {

						String wish = ck[i].getValue();
						request.setAttribute("wish", wish);

					} else {

						System.out.println("Inside For");

					}
				}
			}

		} else {
			System.out.println("Out side for");
		}

		RequestDispatcher rd = request.getRequestDispatcher("WhishListPage.jsp");
		rd.forward(request, response);

		out.close();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}
}
