package com.chirag.core.JDBCExceptionError;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JDBCExceptionError {

	public static void main(String[] args) {

		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost/EMP", "Username", "password");

			java.sql.Statement stmt = con.createStatement();
			
			ResultSet res = stmt.executeQuery("select * from emp");

		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println(e);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		System.out.println("After Connection Established");
	}
}
