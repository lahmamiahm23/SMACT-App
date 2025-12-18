package com.example.inscription.dto;

public class InscriptionDetailsDto {
    private Long id;
    private EtudiantDto etudiant;
    private CoursDto cours;

    // Constructeur sans arguments
    public InscriptionDetailsDto() {
    }

    // Constructeur avec arguments
    public InscriptionDetailsDto(Long id, EtudiantDto etudiant, CoursDto cours) {
        this.id = id;
        this.etudiant = etudiant;
        this.cours = cours;
    }

    // Getters et setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public EtudiantDto getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(EtudiantDto etudiant) {
        this.etudiant = etudiant;
    }

    public CoursDto getCours() {
        return cours;
    }

    public void setCours(CoursDto cours) {
        this.cours = cours;
    }

    @Override
    public String toString() {
        return "InscriptionDetailsDto{" +
                "id=" + id +
                ", etudiant=" + etudiant +
                ", cours=" + cours +
                '}';
    }
}
