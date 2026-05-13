package com.hosni.equipes.service;

import java.util.List;

import com.hosni.equipes.entities.Equipe;
import com.hosni.equipes.entities.Joueur;

public interface JoueurService {
	
	 Joueur saveJoueur(Joueur j);
	 Joueur updateJoueur(Joueur j);
	 void deleteJoueur(Joueur j);
     void deleteJoueurById(Long id);
	 Joueur getJoueur(Long id);
	 List<Joueur> getAllJoueurs();
	 
	 List<Joueur> findByNomJoueur(String nom);
	 List<Joueur> findByNomJoueurContains(String nom);
	 List<Joueur> findByNomAge (String nom, Double age);
	 List<Joueur> findByEquipe (Equipe equipe);
	 List<Joueur> findByEquipeIdEquipe(Long id);
	 List<Joueur> findByOrderByNomJoueurAsc();
	 List<Joueur> trierJoueursNomsAge();

}
