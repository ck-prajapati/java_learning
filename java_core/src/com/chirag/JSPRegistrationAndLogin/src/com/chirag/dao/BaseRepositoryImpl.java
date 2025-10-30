package com.chirag.training.chirag.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Collection;

public abstract class BaseRepositoryImpl<T, E> implements Repository<T, E> {

	@SuppressWarnings("unused")
	private Repository<T, E> repo;

	public BaseRepositoryImpl(Repository<T, E> repo) {
		this.repo = repo;
	}
	// insert
	// update
	// delete

	@Override
	public T save(T t, String query) {
		// jdbc code

		Connection con;
		PreparedStatement stmt;

		try {

			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
			con = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=Shopping", "sa",
					"Lenovo123");

			if (con != null) {

				System.out.println("Connection Successful!");

				String sql = query;

				System.out.println("Base Repo : " + sql);
				stmt = con.prepareStatement(sql);

				ResultSet record = stmt.executeQuery();

				System.out.println(record + " record inserted");
				if (record.next())
					return t;

				con.close();

			} else {
				System.out.println("Connection not found");

			}

		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		return null;
	}

	@Override
	public T get() {

		return null;
	}

	@Override
	public Collection<T> getAll() {
		// TODO Auto-generated method stub
		return null;
	}

}
