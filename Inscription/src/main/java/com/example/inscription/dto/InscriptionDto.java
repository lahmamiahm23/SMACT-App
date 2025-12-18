package com.example.inscription.dto;

import java.util.Date;

public class InscriptionDto {
    private Long id;
    private Long idEtudiant;
    private Long idCours;
    private Date dateInscription;

    // Constructeur sans arguments
    public InscriptionDto() {
    }

    // Constructeur avec arguments
    public InscriptionDto(Long id, Long idEtudiant, Long idCours, Date dateInscription) {
        this.id = id;
        this.idEtudiant = idEtudiant;
        this.idCours = idCours;
        this.dateInscription = dateInscription;
    }

    // Getters et setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIdEtudiant() {
        return idEtudiant;
    }

    public void setIdEtudiant(Long idEtudiant) {
        this.idEtudiant = idEtudiant;
    }

    public Long getIdCours() {
        return idCours;
    }

    public void setIdCours(Long idCours) {
        this.idCours = idCours;
    }

    public Date getDateInscription() {
        return dateInscription;
    }

    public void setDateInscription(Date dateInscription) {
        this.dateInscription = dateInscription;
    }

    @Override
    public String toString() {
        return "InscriptionDto{" +
                "id=" + id +
                ", idEtudiant=" + idEtudiant +
                ", idCours=" + idCours +
                ", dateInscription=" + dateInscription +
                '}';
    }
}
