package com.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.dao.Connexion;
import com.dao.FiliereDao;
import com.entities.Filiere;

public class FiliereDaoImpl implements FiliereDao {

	private Connection connection = Connexion.getConnexion();
	
	@Override
	public boolean saveOrUpdate(Filiere f) {
	
		if(f.getId() != null && this.getById(f.getId()) != null)
			return this.update(f);
		
		return this.create(f);
	}
	
	
	public boolean create(Filiere f) {
		
		if(this.connection == null)
			return false;
		
		try {
			PreparedStatement ps = this.connection.prepareStatement
					("insert into filiere (code, libelle) values (?, ?)",
							PreparedStatement.RETURN_GENERATED_KEYS);
			
			ps.setString(1, f.getCode());
			ps.setString(2, f.getLibelle());
			
			ps.executeUpdate();
			
			ResultSet rs = ps.getGeneratedKeys();
			
			if(rs.next())
				f.setId(rs.getInt(1));
			
			rs.close();
			ps.close();
			
			System.out.println("filiere bien ajoutee ...");
			return true;
			
		}catch(Exception ex) {
			System.out.println("Pb lors de l ajout de la filiere ...");
		}
		
		return false;
	}

	public boolean update(Filiere f) {

		if(this.connection == null)
			return false;
		
		try {
			PreparedStatement ps = this.connection.prepareStatement
					("update filiere set code =?, libelle = ? where idFiliere = ? ");
			
			ps.setString(1, f.getCode());
			ps.setString(2, f.getLibelle());
			ps.setInt(3, f.getId());
			
			ps.executeUpdate();
			
			ps.close();
			
			System.out.println("filiere bien mdf ...");
			return true;
			
		}catch(Exception ex) {
			System.out.println("Pb lors de la mdf de la filiere ...");
		}
		
		return false;
	}

	@Override
	public boolean delete(Filiere f) {
		
		if(this.connection == null)
			return false;
		
		try {
			PreparedStatement ps = this.connection.prepareStatement
					("delete from filiere where idFiliere = ? ");
			
			ps.setInt(1, f.getId());
			
			ps.executeUpdate();
			
			ps.close();
			
			System.out.println("filiere bien supprime ...");
			return true;
			
		}catch(Exception ex) {
			System.out.println("Pb lors de la suppression de la filiere ...");
		}
		
		return false;
	}

	@Override
	public Filiere getById(int id) {
		
		if(this.connection == null)
			return null;
		
		try {
			PreparedStatement ps = this.connection.prepareStatement
					("select * from filiere where idFiliere = ? ");
			
			ps.setInt(1, id);
			
			ResultSet rs = ps.executeQuery();
			Filiere filiere = null;
			
			if(rs.next()) 
			{
				filiere = new Filiere();
				
				filiere.setId(rs.getInt(1));;
				filiere.setCode(rs.getString(2));
				filiere.setLibelle(rs.getString(3));
			}
			
			rs.close();
			ps.close();
			
			return filiere;
			
		}catch(Exception ex) {
			
			System.out.println("Pb lors de getById de filiere ...");
			return null;
		}
	}

	@Override
	public List<Filiere> getAll() {

		if(this.connection == null)
			return null;
		
		try {
			PreparedStatement ps = this.connection.prepareStatement
					("select * from filiere ");
			
			
			ResultSet rs = ps.executeQuery();
			List<Filiere> filieres = new ArrayList<Filiere>();
			
			while(rs.next()) 
			{
				Filiere filiere = new Filiere();
				
				filiere.setId(rs.getInt(1));;
				filiere.setCode(rs.getString(2));
				filiere.setLibelle(rs.getString(3));
				
				filieres.add(filiere);
			}
			
			rs.close();
			ps.close();
			
			return filieres;
			
		}catch(Exception ex) {
			
			System.out.println("Pb lors de getAll de filiere ...");
			return null;
		}

	}

}
