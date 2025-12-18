package com.example.inscription.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data

@AllArgsConstructor
public class Inscription {
    public Inscription() {}
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDateInscription() {
        return dateInscription;
    }

    public void setDateInscription(LocalDate dateInscription) {
        this.dateInscription = dateInscription;
    }

    public Long getIdCours() {
        return idCours;
    }

    public void setIdCours(Long idCours) {
        this.idCours = idCours;
    }

    public Long getIdEtudiant() {
        return idEtudiant;
    }

    public void setIdEtudiant(Long idEtudiant) {
        this.idEtudiant = idEtudiant;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long idEtudiant;
    private Long idCours;

    private LocalDate dateInscription;

    // Constructeur personnalisé avec seulement idEtudiant et idCours
    public Inscription(Long idEtudiant, Long idCours) {
        this.idEtudiant = idEtudiant;
        this.idCours = idCours;
        this.dateInscription = LocalDate.now(); // optionnel : initialise automatiquement la date
    }

}
