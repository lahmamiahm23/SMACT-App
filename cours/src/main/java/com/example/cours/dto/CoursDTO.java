package com.example.cours.dto;

public class CoursDTO {
    private Long id;
    private String nom;
    private String description;
    private int duree;

    // Constructeur sans arguments (OBLIGATOIRE pour la désérialisation JSON)
    public CoursDTO() {
    }

    // Constructeur avec tous les arguments
    public CoursDTO(Long id, String nom, String description, int duree) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.duree = duree;
    }

    // Getters et setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDuree() {
        return duree;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }

    // Méthodes equals et hashCode (recommandé)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CoursDTO coursDTO = (CoursDTO) o;
        return duree == coursDTO.duree &&
                java.util.Objects.equals(id, coursDTO.id) &&
                java.util.Objects.equals(nom, coursDTO.nom) &&
                java.util.Objects.equals(description, coursDTO.description);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, nom, description, duree);
    }

    // Méthode toString (utile pour le débogage)
    @Override
    public String toString() {
        return "CoursDTO{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", description='" + description + '\'' +
                ", duree=" + duree +
                '}';
    }
}
