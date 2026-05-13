package com.hosni.equipes.restcontrollers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.hosni.equipes.entities.Joueur;
import com.hosni.equipes.service.JoueurService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class JoueurRESTController {
	@Autowired
	JoueurService joueurService;
	
	@RequestMapping(path="all",method =RequestMethod.GET)
	public List<Joueur> getAllJoueurs() {
		return joueurService.getAllJoueurs();
	 } 		
	
	@RequestMapping(value="/getbyid/{id}",method = RequestMethod.GET)
	public Joueur getJoueurById(@PathVariable("id") Long id) {	
		return joueurService.getJoueur(id);
    }
	
	@RequestMapping(value="/addjoueur",method = RequestMethod.POST)
	public Joueur createJoueur(@RequestBody Joueur joueur) {
		return joueurService.saveJoueur(joueur);
	}

	@RequestMapping(value="/updatejoueur",method = RequestMethod.PUT)
	public Joueur updateJoueur(@RequestBody Joueur joueur) {
		return joueurService.updateJoueur(joueur);
	}

	@RequestMapping(value="/deljoueur/{id}",method = RequestMethod.DELETE)
	public void deleteJoueur(@PathVariable("id") Long id)
	{
		joueurService.deleteJoueurById(id);
	}
	
	@RequestMapping(value="/joueursequipe/{idEquipe}",method = RequestMethod.GET)
	public List<Joueur> getJoueursByEquipeId(@PathVariable("idEquipe") Long idEquipe) {
		return joueurService.findByEquipeIdEquipe(idEquipe);
	 }
	
	@GetMapping("/auth")
	Authentication getAuth(Authentication auth)
	{
	return auth;
	}


}
