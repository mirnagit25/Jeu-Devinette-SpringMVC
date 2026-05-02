package com.example.demo.entities;
//LE MODEL : C'est la structure de la donnée (le "Modèle" de données).




import java.io.Serializable;  //pour la sécurité


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity // cette class est une table dans ma base de données

public class Utilisateur implements Serializable {
	
@Id	 @GeneratedValue(strategy = GenerationType.IDENTITY) // pg gere les ids des users
	
	private Long id;
	private String username;
	private String password;
	private int score = 0;
	private int niveau = 1;
	private int numeroDevinetteActuelle1 = 1;
	private int numeroDevinetteActuelle2 = 1;
	private int numeroDevinetteActuelle3 = 1;


	
	
	
	
	
	
	//Constructeur vide) : C'est une règle obligatoire pour JPA/Hibernate.
	//Il en a besoin pour créer des objets "vides"
	//avant de les remplir avec les données qui viennent de la base.

	public Utilisateur() {
		super();
	}
	
	//C'est celui que toi tu vas utiliser dans ton code
	//pour créer un nouvel utilisateur rapidement
	
	public Utilisateur(String username, String password) {
		super();
		this.username = username;
		this.password = password;
	}
	
	
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	

	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public int getNiveau() {
		return niveau;
	}

	public void setNiveau(int niveau) {
		this.niveau = niveau;
	}

	public int getNumeroDevinetteActuelle1() {
		return numeroDevinetteActuelle1;
	}

	public void setNumeroDevinetteActuelle1(int numeroDevinetteActuelle1) {
		this.numeroDevinetteActuelle1 = numeroDevinetteActuelle1;
	}

	public int getNumeroDevinetteActuelle2() {
		return numeroDevinetteActuelle2;
	}

	public void setNumeroDevinetteActuelle2(int numeroDevinetteActuelle2) {
		this.numeroDevinetteActuelle2 = numeroDevinetteActuelle2;
	}

	public int getNumeroDevinetteActuelle3() {
		return numeroDevinetteActuelle3;
	}

	public void setNumeroDevinetteActuelle3(int numeroDevinetteActuelle3) {
		this.numeroDevinetteActuelle3 = numeroDevinetteActuelle3;
	}


	
	

}