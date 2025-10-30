package com.chirag.training.chirag.service;

import java.sql.SQLException;

import com.chirag.training.chirag.dao.Repository;
import com.chirag.training.chirag.dao.UserDAOImpl;
import com.chirag.training.chirag.user.User;

//User
public class UserServiceImpl implements UserService {

	Repository<User, Integer> repo = new UserDAOImpl(null);

	@Override
	public User save(User u, String query) {
		return repo.save(u, query);
	}

	@Override
	public User insert(User t) {
		return t;

	}

	@Override
	public String userValidate(User user) throws SQLException {
			return null;
	}

}
