package com.beans;

import java.util.List;

import com.entities.Filiere;
import com.service.FiliereService;
import com.service.impl.FiliereServiceImpl;

public class FiliereBean {

	private Filiere filiere;
	private FiliereService filiereService;
	private boolean modifyContext;
	
	public FiliereBean() {
		this.filiere = new Filiere();
		this.filiereService = new FiliereServiceImpl();
		this.modifyContext = false;
	}

	public Filiere getFiliere() {
		return filiere;
	}

	public void setFiliere(Filiere filiere) {
		this.filiere = filiere;
	}
	
	public boolean isModifyContext() {
		return modifyContext;
	}

	public void setModifyContext(boolean modifyContext) {
		this.modifyContext = modifyContext;
	}

	public List<Filiere> getFilieres() {
		return this.filiereService.getSortedFiliere();
	}
	
	public String getLabel() {
		return (this.isModifyContext() ? "Modifier" : "Ajouter");
	}
	
}
