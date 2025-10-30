package com.chirag.training.chirag.dao;

import java.sql.SQLException;

import com.chirag.training.chirag.user.User;

public class UserDAOImpl extends BaseRepositoryImpl<User, Integer> {

	public UserDAOImpl(Repository<User, Integer> repo) {
		super(repo);

	}

	public String insert(User t) throws SQLException {

		String sql = "insert into shopping_reg_user(first_name,last_name,address,contact_no,email_id,username,password) values('"
				+ t.getFirstName() + "','" + t.getLastName() + "','" + t.getAddress() + "','" + t.getContact() + "','"
				+ t.getEmail() + "','" + t.getUserName() + "','" + t.getPass() + "');";
		System.out.println(sql);

		return sql;

	}

	public String userValidate(User t) throws SQLException {
		User user = t;
		String sql = "select * from shopping_reg_user where username='" + user.getUserName() + "' and password='"
				+ user.getPass() + "';";
		System.out.println(sql);
		return sql;

	}
	//
	// @Override
	// public User save(User u) {
	// // TODO Auto-generated method stub
	// return null;
	// }

	@Override
	public User save(User u) {
		// TODO Auto-generated method stub
		return null;
	}

}
