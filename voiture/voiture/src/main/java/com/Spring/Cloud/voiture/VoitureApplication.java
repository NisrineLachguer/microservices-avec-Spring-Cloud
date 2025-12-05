package com.Spring.Cloud.voiture;

import com.Spring.Cloud.voiture.Repositories.VoitureRepository;
import com.Spring.Cloud.voiture.Services.ClientService;
import com.Spring.Cloud.voiture.entities.Client;
import com.Spring.Cloud.voiture.entities.Voiture;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableFeignClients // Ajout de cette annotation
public class VoitureApplication {

    public static void main(String[] args) {
        SpringApplication.run(VoitureApplication.class, args);
    }

    @Bean
    CommandLineRunner initialiserBaseH2(VoitureRepository voitureRepository, ClientService clientService) {
        return args -> {
            try {
                Client c1 = clientService.clientById(2L);
                Client c2 = clientService.clientById(1L);

                System.out.println("**************************");
                System.out.println("Client 2 - Id: " + c2.getId());
                System.out.println("Client 2 - Nom: " + c2.getNom());
                System.out.println("**************************");
                System.out.println("Client 1 - Id: " + c1.getId());
                System.out.println("Client 1 - Nom: " + c1.getNom());
                System.out.println("Client 1 - Age: " + c1.getAge());
                System.out.println("**************************");

                // Sauvegarder les voitures
                voitureRepository.save(new Voiture(1L, "Toyota", "A 25 333", "Corolla", 1L, c2));
                voitureRepository.save(new Voiture(2L, "Renault", "B 6 3456", "Megane", 1L, c2));
                voitureRepository.save(new Voiture(3L, "Peugeot", "A 55 4444", "301", 2L, c1));

                System.out.println("3 voitures initialisées avec succès!");

            } catch (Exception e) {
                System.err.println("Erreur lors de l'initialisation: " + e.getMessage());
                System.out.println("Assurez-vous que SERVICE-CLIENT est démarré!");
            }
        };
    }
}