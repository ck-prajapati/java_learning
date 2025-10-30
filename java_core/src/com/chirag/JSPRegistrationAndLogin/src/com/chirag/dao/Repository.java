package com.chirag.training.chirag.dao;

import java.util.Collection;

/**
 * This is a generic DAO interface.
 * 
 * @author Lenovo
 *
 * @param <T>
 * @param <PK>
 */
public interface Repository<T, PK> {

	T save(T u);

	T get();

	Collection<T> getAll();

	T save(T t, String sql);

}
