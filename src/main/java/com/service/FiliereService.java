package com.service;

import java.util.List;
import com.entities.Filiere;

public interface FiliereService {
	List<Filiere> getSortedFiliere();
	boolean saveOrUpdate(Filiere f);
	boolean delete(Filiere f);
	Filiere getById(int id);
}
