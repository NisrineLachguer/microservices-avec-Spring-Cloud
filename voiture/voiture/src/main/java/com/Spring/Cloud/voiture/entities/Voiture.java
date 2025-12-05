package com.Spring.Cloud.voiture.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Voiture {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;
    private String marque;
    private String matricule;
    private String model;

    // Rename to clientId (Java convention) and map to existing column "id_client"
    @Column(name = "id_client")
    private Long clientId;

    @Transient
    private Client client;

}