package com.hosni.equipes.entities;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;

@Entity
public class Joueur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idJoueur;

    private String nomJoueur;

    private Double ageJoueur;

    private String poste;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateCreation;

    @ManyToOne
    private Equipe equipe;

    public Joueur() {
    }

    public Joueur(String nomJoueur, Double ageJoueur, String poste) {
        this.nomJoueur = nomJoueur;
        this.ageJoueur = ageJoueur;
        this.poste = poste;
    }

    @PrePersist
    public void prePersist() {
        this.dateCreation = LocalDate.now();
    }

    public Long getIdJoueur() {
        return idJoueur;
    }

    public void setIdJoueur(Long idJoueur) {
        this.idJoueur = idJoueur;
    }

    public String getNomJoueur() {
        return nomJoueur;
    }

    public void setNomJoueur(String nomJoueur) {
        this.nomJoueur = nomJoueur;
    }

    public Double getAgeJoueur() {
        return ageJoueur;
    }

    public void setAgeJoueur(Double ageJoueur) {
        this.ageJoueur = ageJoueur;
    }

    public String getPoste() {
        return poste;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Equipe getEquipe() {
        return equipe;
    }

    public void setEquipe(Equipe equipe) {
        this.equipe = equipe;
    }

    @Override
    public String toString() {
        return "Joueur{" +
                "idJoueur=" + idJoueur +
                ", nomJoueur='" + nomJoueur + '\'' +
                ", ageJoueur=" + ageJoueur +
                ", poste='" + poste + '\'' +
                ", dateCreation=" + dateCreation +
                '}';
    }
}