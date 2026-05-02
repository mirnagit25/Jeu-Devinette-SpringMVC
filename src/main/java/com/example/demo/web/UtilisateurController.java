// le controller c'est lui qui reçoit les clics de l'utilisateur sur le navigateur 

//et qui décide quoi faire (demander au Repository ou afficher une page).




//LE CONTROLLEUR : Son rôle : Il reçoit les requêtes, appelle les bonnes fonctions et choisit quelle page afficher.
// lie entre le modele et la vue 

package com.example.demo.web;


import com.example.demo.dao.UtilisateurRepository;

import com.example.demo.entities.Utilisateur;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller //cette classe qui va répondre aux adresses URL tapées dans le navigateur".
public class UtilisateurController {

	//On crée une variable pour appeler le Repository.
    private final UtilisateurRepository uRep;
    
    
    //le Controller a besoin du Repository
    //on declare notre acces à la base de données
    public UtilisateurController(UtilisateurRepository uRep) {
        this.uRep = uRep;
    }
    
    //afficher le page de connexion / inscription
    @GetMapping("/login") 			//s'execute quand le user tape dans l'url /login
    
    
    
    	// on met un objet user tout neuf dans "Model" pour que thymeleaf prepare les cases du formulaire
    	//spring fais ça "Model model = new Model()" pour moi 
    	public String pageLogin(Model model) {
        model.addAttribute("utilisateur", new Utilisateur());
        return "login"; // on affiche le fichier login.html
    }

    @PostMapping("/register")
    public String inscrire(@ModelAttribute Utilisateur u, Model model) {
        // 1. On cherche si un utilisateur avec ce nom existe déjà
        Utilisateur userExistant = uRep.findByUsername(u.getUsername());

        // 2. Si on trouve quelqu'un, on renvoie une erreur sur la page de login
        if (userExistant != null) {
            model.addAttribute("erreur", "Ce nom d'utilisateur est déjà pris !");
            // On remet un objet vide pour ne pas garder les anciennes saisies si on veut
            model.addAttribute("utilisateur", new Utilisateur()); 
            return "login"; // On reste sur la page pour qu'il change de pseudo
        }

        // 3. Si personne n'existe, on enregistre normalement     // Utilise RedirectAttributes pour passer un message à travers une redirection
        uRep.save(u);
        return "redirect:/login?success=true";
    }
    
    //afficher la page de connexion (login)
    @PostMapping("/connexion")
    public String connecter(@ModelAttribute Utilisateur u, Model model, HttpSession session) {
    	
    	//on cherche le user dans la base par son username 
    	Utilisateur userEnBase = uRep.findByUsername(u.getUsername());
    	
    	//on vérifie d'abord si l'utilisateur existe
    	if (userEnBase == null) {
    		model.addAttribute("erreur", "Nom d'utilisateur inexistant");
    		return "login";
    	}
    	
    	//si le user existe dans la base on vérifie si son password est le bon
    	
    	if (!userEnBase.getPassword().equals(u.getPassword())) {
    		model.addAttribute("erreur", "Mot de passe incorrect");
    		return "login";
    	}
    		session.setAttribute("userConnecte", userEnBase);
    		return "redirect:/accueil";//page principale
    	
    }
    
    
    
    @GetMapping("/accueil")
    public String afficherAccueil(HttpSession session, Model model) {
    	Utilisateur u = (Utilisateur) session.getAttribute("userConnecte");
    	if(u== null) return "redirect:/login"; //si session expiré
    	
    	model.addAttribute("user", u);
    	return"accueil";
    }
    
    
    @PostMapping("/repondre")
    public String verifierReponse(@RequestParam String reponseUser, HttpSession session) {
        Utilisateur u = (Utilisateur) session.getAttribute("userConnecte");
        if (u == null) return "redirect:/login";
        
        // Logique de vérification
        if (reponseUser.equalsIgnoreCase("la bonne reponse")) {
            u.setScore(u.getScore() + 1);
            
            // Mise à jour du niveau si nécessaire 
            if (u.getScore() >= 10 && u.getScore() < 20) u.setNiveau(2);
            else if (u.getScore() >= 20) u.setNiveau(3);
            
            uRep.save(u);
        }
        
        // CE RETURN ÉTAIT MANQUANT :
        // Qu'il ait raison ou tort, on le redirige vers l'accueil pour voir son score mis à jour
        return "redirect:/accueil"; 
    }
    
    
    }
    
