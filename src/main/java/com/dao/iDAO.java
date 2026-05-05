package com.dao;

import java.util.List;


public interface iDAO <T> {

	boolean saveOrUpdate(T f);
	boolean delete(T f);
	T getById(int id);
	List<T> getAll();
}
