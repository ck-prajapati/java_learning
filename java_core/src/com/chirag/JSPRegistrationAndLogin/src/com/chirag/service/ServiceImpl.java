package com.chirag.training.chirag.service;

import com.chirag.training.chirag.dao.Repository;

//User
public class ServiceImpl<T> implements Service<T> {

	Repository<T, Integer> repo = null;

	public ServiceImpl(Repository<T, Integer> repo) {
		this.repo = repo;
	}

	@Override
	public T save(T u, String query) {
		return (T) repo.save(u, query);
	}

	@Override
	public T insert(T t) {
		return t;

	}

}
