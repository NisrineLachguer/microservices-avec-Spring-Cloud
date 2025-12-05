package com.Spring.Cloud.voiture.Controllers;

import com.Spring.Cloud.voiture.Repositories.VoitureRepository;
import com.Spring.Cloud.voiture.Services.VoitureService;
import com.Spring.Cloud.voiture.Services.ClientService; // Import correct
import com.Spring.Cloud.voiture.entities.Client;
import com.Spring.Cloud.voiture.entities.Voiture;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class VoitureController {

    @Autowired
    private VoitureRepository voitureRepository;

    @Autowired
    private VoitureService voitureService;

    @Autowired
    private ClientService clientService; // Utilise le bon Service

    @GetMapping(value = "/voitures", produces = {"application/json"})
    public ResponseEntity<Object> findAll() {
        try {
            List<Voiture> voitures = voitureService.findAll();
            return ResponseEntity.ok(voitures);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error fetching voitures: " + e.getMessage());
        }
    }

    @GetMapping("/voitures/{id}")
    public ResponseEntity<Object> findById(@PathVariable Long id) {
        try {
            Voiture voiture = voitureService.findById(id);
            if (voiture != null) {
                return ResponseEntity.ok(voiture);
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Voiture not found with ID: " + id);
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error fetching voiture: " + e.getMessage());
        }
    }

    @GetMapping("/voitures/client/{id}")
    public ResponseEntity<Object> findByClient(@PathVariable Long id) {
        try {
            List<Voiture> voitures = voitureService.findByClient(id);
            return ResponseEntity.ok(voitures);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error fetching voitures for client: " + e.getMessage());
        }
    }

    @PostMapping("/voitures/{clientId}")
    public ResponseEntity<Object> save(@PathVariable Long clientId, @RequestBody Voiture voiture) {
        try {
            // Vérifier si le client existe
            Client client = clientService.clientById(clientId);
            if (client == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Client not found with ID: " + clientId);
            }

            // Définir l'ID client
            voiture.setClientId(clientId);
            voiture.setClient(client);

            // Sauvegarder la voiture
            Voiture savedVoiture = voitureService.enregistrerVoiture(voiture);
            return ResponseEntity.ok(savedVoiture);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error saving voiture: " + e.getMessage());
        }
    }

    @PostMapping("/voitures")
    public ResponseEntity<Object> saveVoiture(@RequestBody Voiture voiture) {
        try {
            if (voiture.getClientId() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Client ID is required");
            }

            // Vérifier si le client existe
            Client client = clientService.clientById(voiture.getClientId());
            if (client == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Client not found with ID: " + voiture.getClientId());
            }

            voiture.setClient(client);
            Voiture savedVoiture = voitureService.save(voiture);
            return ResponseEntity.ok(savedVoiture);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error saving voiture: " + e.getMessage());
        }
    }

    @PutMapping("/voitures/{id}")
    public ResponseEntity<Object> update(@PathVariable Long id, @RequestBody Voiture updatedVoiture) {
        try {
            Voiture existingVoiture = voitureRepository.findById(id)
                    .orElse(null);

            if (existingVoiture == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Voiture not found with ID: " + id);
            }

            // Mettre à jour les champs
            if (updatedVoiture.getMatricule() != null) {
                existingVoiture.setMatricule(updatedVoiture.getMatricule());
            }
            if (updatedVoiture.getMarque() != null) {
                existingVoiture.setMarque(updatedVoiture.getMarque());
            }
            if (updatedVoiture.getModel() != null) {
                existingVoiture.setModel(updatedVoiture.getModel());
            }
            if (updatedVoiture.getClientId() != null) {
                existingVoiture.setClientId(updatedVoiture.getClientId());
            }

            Voiture savedVoiture = voitureRepository.save(existingVoiture);
            return ResponseEntity.ok(savedVoiture);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error updating voiture: " + e.getMessage());
        }
    }
}