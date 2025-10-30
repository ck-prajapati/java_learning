package com.chirag.training.chirag.service;

//import com.chirag.training.chirag.user.User;

public interface Service<E> {

	E save(E u, String query);

	E insert(E t);

}
