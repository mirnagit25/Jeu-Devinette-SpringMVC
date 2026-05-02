package com.example.demo.web;

import org.springframework.stereotype.Controller;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.dao.UtilisateurRepository;
import com.example.demo.entities.Utilisateur;
import com.example.demo.models.Devinette;

import org.springframework.ui.Model;
import jakarta.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


@Controller
public class JeuController {
	
	private final UtilisateurRepository uRep;
	
	public JeuController(UtilisateurRepository uRep) {
		this.uRep = uRep;
	}
	
	// Méthode helper pour obtenir toutes les devinettes par niveau
	private List<Devinette> getDevinettes(int niv) {
		List<Devinette> devinettes = new ArrayList<>();
		
		if (niv == 1) {
			devinettes.add(new Devinette("Je commence par \"e\". Je finis par \"e\". Je contiens une lettre. Qui suis-je ?", "Une enveloppe", "niv1_dev1.jpg"));
			devinettes.add(new Devinette("Plus j'ai de gardiens, moins je suis gardé. Qui suis-je ?", "Un secret", "niv1_dev2.jpg"));
			devinettes.add(new Devinette("Je fais le tour du monde tout en restant dans mon coin. Qui suis-je ?", "Un timbre", "niv1_dev3.jpg"));
			devinettes.add(new Devinette("Qu'est-ce qui est plein de trous mais retient l'eau ?", "Une éponge", "niv1_dev4.jpg"));
			devinettes.add(new Devinette("Quelle est la monnaie des poissons ?", "Les sous marins", "niv1_dev5.jpg"));
			devinettes.add(new Devinette("Qu'est-ce qui peut remplir tout un espace sans prendre de place ?", "La lumière", "niv1_dev6.jpg"));
			devinettes.add(new Devinette("Qu'est-ce qui a des aiguilles mais ne coupe pas ?", "Une horloge", "niv1_dev7.jpg"));
			devinettes.add(new Devinette("Je parle toutes les langues sans en avoir appris aucune. Qui suis-je ?", "L'écho", "niv1_dev8.jpg"));
			devinettes.add(new Devinette("Mes villes sont vides, mes montagnes sont plates, mes océans et mes fleuves sont secs. Qui suis-je ?", "Une carte", "niv1_dev9.jpg"));
			devinettes.add(new Devinette("Qu'est-ce qui a 13 carreaux mais pas de fenêtres ?", "Un jeu de 52 cartes", "niv1_dev10.jpg"));
		} else if (niv == 2) {
			devinettes.add(new Devinette("Je monte et je descends en même temps. Je monte vers le ciel et descends vers le sol. Que suis-je ?", "Une balançoire", "niv2_dev1.jpg"));
			devinettes.add(new Devinette("Qu'est-ce qui peut être mesuré mais n'a ni longueur, ni largeur, ni hauteur ?", "La température", "niv2_dev2.jpg"));
			devinettes.add(new Devinette("Quelle est cette chose qu'on prend avant même de la voir ?", "Une photo", "niv2_dev3.jpg"));
			devinettes.add(new Devinette("Tu me vois en été et presque jamais en hiver et, que je sois grand ouvert ou fermé, je me trouve entre tes mains, qui suis-je ?", "Un éventail", "niv2_dev4.jpg"));
			devinettes.add(new Devinette("Je suis une partie de l'être humain capable de multiplier sa taille par 9, qui suis-je ?", "La pupille", "niv2_dev5.jpg"));
			devinettes.add(new Devinette("Qu'est-ce qui a quatre doigts, un pouce, mais n'est pas vivant ?", "Un gant", "niv2_dev6.jpg"));
			devinettes.add(new Devinette("Qu'est-ce qui apparaît une fois en une minute, deux fois en un moment, mais jamais en cent ans ?", "La lettre M", "niv2_dev7.jpg"));
			devinettes.add(new Devinette("On peut me voir dans l'eau, mais je ne suis jamais mouillé. Que suis-je ?", "Un reflet", "niv2_dev8.jpg"));
			devinettes.add(new Devinette("Je suis immobile durant ma vie et me promène durant ma mort, qui suis-je ?", "Une feuille d'arbre", "niv2_dev9.jpg"));
			devinettes.add(new Devinette("Je suis un mot de 6 lettres qui compte 5 voyelles, qui suis-je ?", "Oiseau", "niv2_dev10.jpg"));
		} else if (niv == 3) {
			devinettes.add(new Devinette("Je grandis sans être vivant. Je n'ai pas de poumon, mais j'ai besoin d'air pour vivre.", "Le feu", "niv3_dev1.jpg"));
			devinettes.add(new Devinette("Je suis grand quand je suis jeune et petit quand je suis vieux. Je rayonne de vie et le vent est mon plus grand ennemi. Que suis-je ?", "Une bougie", "niv3_dev2.jpg"));
			devinettes.add(new Devinette("Qu'est-ce qui disparaît dès que tu dis son nom ?", "Le silence", "niv3_dev3.jpg"));
			devinettes.add(new Devinette("Je suis le seul aliment qu'on met au frigo, mais qui reste toujours chaud. Qui suis-je ?", "Le piment", "niv3_dev4.jpg"));
			devinettes.add(new Devinette("Qu'est-ce qui ne peut être brûlé dans un feu ni noyé dans l'eau ?", "La glace", "niv3_dev5.jpg"));
			devinettes.add(new Devinette("Tourne-moi sur le côté, et je suis tout. Coupe-moi en deux et je ne suis rien. Que suis-je ?", "Le nombre 8", "niv3_dev6.jpg"));
			devinettes.add(new Devinette("Plus on en retire, plus ça devient grand ?", "Un trou", "niv3_dev7.jpg"));
			devinettes.add(new Devinette("Plus je suis vide, plus je suis léger ?", "Un ballon", "niv3_dev8.jpg"));
			devinettes.add(new Devinette("Les gens m'achètent pour manger, mais ne me mangent jamais. Que suis-je ?", "Une assiette", "niv3_dev9.jpg"));
			devinettes.add(new Devinette("Elle existe depuis des millions d'années, mais n'a jamais plus d'un mois d'âge. Qu'est-ce que c'est ?", "La lune", "niv3_dev10.jpg"));
		}
		return devinettes;
	}
	

	
	@GetMapping("/joueur")
	public String afficherDevinette(@RequestParam("niv") int niv, @RequestParam(value = "devinette", required = false, defaultValue = "0") int devinette, HttpSession session, Model model) {
	    Utilisateur u = (Utilisateur) session.getAttribute("userConnecte");
	    if (u == null) return "redirect:/login";
	    
	    int num;
	    if (devinette > 0) {
	        num = devinette;
	    } else {
	        if (niv == 1) num = u.getNumeroDevinetteActuelle1();
	        else if (niv == 2) num = u.getNumeroDevinetteActuelle2();
	        else num = u.getNumeroDevinetteActuelle3();
	    }

	 // Remplace le bloc if (num > 10 || devinette > 0) par celui-ci :
	    int progressionLue;
	    if (niv == 1) progressionLue = u.getNumeroDevinetteActuelle1();
	    else if (niv == 2) progressionLue = u.getNumeroDevinetteActuelle2();
	    else progressionLue = u.getNumeroDevinetteActuelle3();

	    if (progressionLue > 10 || devinette > 0) {
	        model.addAttribute("afficherReponses", true);
	        model.addAttribute("niveau", niv);
	        model.addAttribute("devinetteActuelle", (devinette == 0) ? 1 : devinette);
	        model.addAttribute("devinettes", getDevinettes(niv));
	        model.addAttribute("user", u);
	        return "joueur";
	    }
	    
	    // 3. Préparation des variables (L'IMAGE UTILISE MAINTENANT 'num')
	    String titreDevinette = "Devinette n°" + num + " de niveau " + niv;
	    String imageIndice = "niv" + niv + "_dev" + num + ".jpg"; // Vérifie bien que c'est .jpg en minuscule
	    
	    // On récupère l'énoncé et la réponse pour le mode "déjà fini"
	    List<Devinette> toutesLesDevs = getDevinettes(niv);
	 // On récupère l'objet Devinette complet
	    Devinette actuelle = toutesLesDevs.get(num - 1);

	    boolean dejaFini = (u.getNiveau() > niv);
	 // Il n'est la "dernière" que si on a RÉELLEMENT fini le niveau
	    boolean estDerniereDevinette = (num == 10 && !dejaFini);
	    model.addAttribute("user", u);
	    model.addAttribute("niveau", niv);
	    model.addAttribute("numDevinette", num);
	    model.addAttribute("titreDevinette", titreDevinette);
	    model.addAttribute("question", actuelle.getQuestion());
	    model.addAttribute("indiceImg", imageIndice);
	    model.addAttribute("dejaFini", dejaFini);
	    model.addAttribute("reponseCorrecte", actuelle.getReponse());
	    model.addAttribute("estDerniereDevinette", estDerniereDevinette);
	    model.addAttribute("afficherReponses", false);
	    
	    return "joueur";
	}
	@PostMapping("/validerReponse")
	public String verifier(@RequestParam("reponseUser") String reponseUser, @RequestParam("niv") int niv, HttpSession session) {
	    Utilisateur u = (Utilisateur) session.getAttribute("userConnecte");
	    if (u == null) return "redirect:/login";

	    // 1. On récupère le numéro de la devinette en cours pour ce niveau
	    int num;
	    if (niv == 1) num = u.getNumeroDevinetteActuelle1();
	    else if (niv == 2) num = u.getNumeroDevinetteActuelle2();
	    else num = u.getNumeroDevinetteActuelle3();

	    // 2. On récupère la liste des devinettes pour comparer la réponse
	    List<Devinette> toutesLesDevs = getDevinettes(niv);
	    
	    // Sécurité : on vérifie que le numéro ne dépasse pas la taille de la liste
	    if (num > toutesLesDevs.size()) {
	        return "redirect:/accueil";
	    }

	    // On récupère l'objet Devinette correspondant (index = num - 1)
	    Devinette actuelle = toutesLesDevs.get(num - 1);

	    // 3. Comparaison de la réponse (ignore les majuscules/minuscules)
	    if (reponseUser != null && reponseUser.equalsIgnoreCase(actuelle.getReponse())) {
	        
	        // Augmenter le score global (max 30)
	        if (u.getScore() < 30) {
	            u.setScore(u.getScore() + 1);
	        }

	        // Avancer dans la progression du niveau actuel
	        if (niv == 1) u.setNumeroDevinetteActuelle1(num + 1);
	        else if (niv == 2) u.setNumeroDevinetteActuelle2(num + 1);
	        else u.setNumeroDevinetteActuelle3(num + 1);

	        // Si c'était la 10ème devinette, on gère la fin du niveau
	        if (num == 10) {
	            // Débloquer le niveau suivant si nécessaire
	            if (u.getNiveau() == niv && u.getNiveau() < 3) {
	                u.setNiveau(niv + 1);
	            }
	            uRep.save(u);
	            // On redirige vers l'accueil pour montrer le succès ou le nouveau niveau débloqué
	            return "redirect:/accueil";
	        }

	        // Sauvegarder et passer à la devinette suivante du même niveau
	        uRep.save(u);
	        return "redirect:/joueur?niv=" + niv; 
	    }

	    // Si la réponse est fausse
	    return "redirect:/joueur?niv=" + niv + "&error=1";
	}
}
