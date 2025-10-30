package com.chirag.training.chirag.service;

import java.sql.SQLException;

import com.chirag.training.chirag.user.User;

//import com.chirag.training.chirag.user.User;

public interface UserService extends Service<User>{

	String userValidate(User user) throws SQLException, SQLException;

}
