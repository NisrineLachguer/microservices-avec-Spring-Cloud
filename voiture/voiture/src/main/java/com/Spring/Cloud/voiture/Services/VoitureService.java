package com.Spring.Cloud.voiture.Services;

import com.Spring.Cloud.voiture.Repositories.VoitureRepository;
import com.Spring.Cloud.voiture.entities.Client;
import com.Spring.Cloud.voiture.entities.Voiture;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VoitureService {

    @Autowired
    private VoitureRepository voitureRepository;

    @Autowired
    private ClientService clientService;

    // Récupérer toutes les voitures avec leurs clients
    public List<Voiture> findAll() {
        List<Voiture> voitures = voitureRepository.findAll();

        // Pour chaque voiture, récupérer le client via Feign
        voitures.forEach(voiture -> {
            try {
                Client client = clientService.clientById(voiture.getClientId());
                voiture.setClient(client);
            } catch (Exception e) {
                System.err.println("Client non trouvé pour ID: " + voiture.getClientId());
            }
        });

        return voitures;
    }

    // Récupérer une voiture par ID avec son client
    public Voiture findById(Long id) {
        Voiture voiture = voitureRepository.findById(id).orElse(null);
        if (voiture != null) {
            try {
                Client client = clientService.clientById(voiture.getClientId());
                voiture.setClient(client);
            } catch (Exception e) {
                System.err.println("Client non trouvé pour ID: " + voiture.getClientId());
            }
        }
        return voiture;
    }

    // Méthode enregistrerVoiture (alias de save)
    public Voiture enregistrerVoiture(Voiture voiture) {
        return voitureRepository.save(voiture);
    }

    // Sauvegarder une voiture (alias)
    public Voiture save(Voiture voiture) {
        return enregistrerVoiture(voiture);
    }

    // Rechercher les voitures d'un client
    public List<Voiture> findByClient(Long clientId) {
        List<Voiture> voitures = voitureRepository.findByClientId(clientId);

        // Récupérer les informations du client pour chaque voiture
        voitures.forEach(voiture -> {
            try {
                Client client = clientService.clientById(clientId);
                voiture.setClient(client);
            } catch (Exception e) {
                System.err.println("Client non trouvé pour ID: " + clientId);
            }
        });

        return voitures;
    }
}