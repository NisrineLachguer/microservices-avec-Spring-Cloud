package com.Spring.Cloud.voiture.Repositories;

import com.Spring.Cloud.voiture.entities.Voiture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VoitureRepository extends JpaRepository<Voiture, Long> {

    // Rechercher les voitures par ID client (utilise la propriété clientId de l'entité)
    List<Voiture> findByClientId(Long clientId);
}