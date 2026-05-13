package com.hosni.equipes.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.hosni.equipes.entities.Equipe;

@RepositoryRestResource(path = "equipes")
public interface EquipeRepository extends JpaRepository<Equipe, Long> {

}
