// Accès aux données (DAO) : Le Repository (le lien avec PostgreSQL).
//C'est ce qu'on appelle la couche DAO (Data Access Object) ou couche de persistance.
//C'est le lien technique avec la base de données.


package com.example.demo.dao;


import com.example.demo.entities.Utilisateur;




import org.springframework.data.jpa.repository.JpaRepository;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
	// Spring va créer tout seul la requête : SELECT * FROM utilisateur WHERE username = ?
    Utilisateur findByUsername(String username);
    
    }


//Le Repository est le lien entre ton code et la base de données. 
//C'est lui qui transforme tes objets Java en lignes dans PostgreSQL.