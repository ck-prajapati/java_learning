package com.chirag.JSPRegistrationAndLogin.src.com.chirag.controller;

import com.chirag.training.chirag.dao.UserDAOImpl;
import com.chirag.training.chirag.service.UserServiceImpl;
import com.chirag.training.chirag.user.User;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;

/**
 * Servlet implementation class MyServlet
 */
// @WebServlet("/MyServlet")
public class MyServlet extends HttpServlet {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response) throws ServletException,
            IOException {

        response.setContentType("text/html");

        // Create DTO. which will only be used in Servlet and UI (jstl)
        // Create Entity. and save.

        // User
        // UserRegisterDTO
        // Service - operations. checks. save
        // new JDBCRepo();
        // new HibernateRepo();
        // new XMLRepo();
        // Repo save

        UserServiceImpl userService = new UserServiceImpl();

        String fname = request.getParameter("fname");
        String lname = request.getParameter("lname");
        String address = request.getParameter("address");
        String cont = request.getParameter("contact_no");
        String email = request.getParameter("email");
        String uname = request.getParameter("uname");
        String pwd = request.getParameter("pwd");

        User user = new User();

        // set params
        user.setFirstName(fname);
        user.setLastName(lname);
        user.setAddress(address);
        user.setContact(cont);
        user.setEmail(email);
        user.setUserName(uname);
        user.setPass(encrypt(pwd));

        UserDAOImpl userdao = new UserDAOImpl(null);

        String record = null;
        try {
            record = userdao.insert(user);
            // userdao.save(record);
            userService.save(user, record);
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        if (record != null) {
            response.sendRedirect("LoginPage.jsp");
        }

    }

    public static String encrypt(String str) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException(
                    "String to encrypt cannot be null or zero length");
        }

        StringBuffer hexString = new StringBuffer();

        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            md.update(str.getBytes());
            byte[] hash = md.digest();

            for (int i = 0; i < hash.length; i++) {
                if ((0xff & hash[i]) < 0x10) {
                    hexString.append(
                            "0" + Integer.toHexString((0xFF & hash[i])));
                } else {
                    hexString.append(Integer.toHexString(0xFF & hash[i]));
                }
            }
        } catch (NoSuchAlgorithmException e) {

        }

        return hexString.toString();
    }

}
