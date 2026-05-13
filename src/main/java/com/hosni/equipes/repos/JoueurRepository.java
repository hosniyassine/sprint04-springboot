package com.hosni.equipes.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hosni.equipes.entities.Equipe;
import com.hosni.equipes.entities.Joueur;

public interface JoueurRepository extends JpaRepository<Joueur, Long> {
	List<Joueur> findByNomJoueur(String nom);
	List<Joueur> findByNomJoueurContains(String nom);   
	
	@Query("select j from Joueur j where j.nomJoueur like %:nom and j.ageJoueur > :age")
	List<Joueur> findByNomAge (@Param("nom") String nom, @Param("age") Double age);
    
	@Query("select j from Joueur j where j.equipe = ?1")
	List<Joueur> findByEquipe (Equipe equipe);
	
	List<Joueur> findByEquipeIdEquipe(Long id);
	
	List<Joueur> findByOrderByNomJoueurAsc();
	
	@Query("select j from Joueur j order by j.nomJoueur ASC, j.ageJoueur DESC")
	List<Joueur> trierJoueursNomsAge ();
	              
}
