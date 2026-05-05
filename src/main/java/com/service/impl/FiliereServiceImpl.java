package com.service.impl;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;


import com.dao.FiliereDao;
import com.dao.impl.FiliereDaoImpl;
import com.entities.Filiere;
import com.service.FiliereService;

public class FiliereServiceImpl implements FiliereService {

	private FiliereDao filiereDao = new FiliereDaoImpl() ;
	
	@Override
	public List<Filiere> getSortedFiliere() {
		
		List<Filiere> filieres = this.filiereDao.getAll();
		
		Collections.sort(filieres, new Comparator<Filiere>() {

			@Override
			public int compare(Filiere o1, Filiere o2) {
				
				return o1.getId() - o2.getId();
			}
		});
		
		return filieres;
	}

	@Override
	public boolean saveOrUpdate(Filiere f) {
		return this.filiereDao.saveOrUpdate(f);
	}

	@Override
	public boolean delete(Filiere f) {
		return this.filiereDao.delete(f);
	}

	@Override
	public Filiere getById(int id) {
		return this.filiereDao.getById(id);
	}

}
