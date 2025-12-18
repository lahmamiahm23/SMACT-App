package com.example.etudient.dto;

public class EtudiantDTO {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;

    // Constructeur sans arguments (OBLIGATOIRE)
    public EtudiantDTO() {
    }

    // Constructeur avec tous les arguments
    public EtudiantDTO(Long id, String nom, String prenom, String email, String telephone) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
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

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    // Méthodes equals et hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EtudiantDTO that = (EtudiantDTO) o;
        return java.util.Objects.equals(id, that.id) &&
                java.util.Objects.equals(nom, that.nom) &&
                java.util.Objects.equals(prenom, that.prenom) &&
                java.util.Objects.equals(email, that.email) &&
                java.util.Objects.equals(telephone, that.telephone);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, nom, prenom, email, telephone);
    }

    // Méthode toString
    @Override
    public String toString() {
        return "EtudiantDTO{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                ", telephone='" + telephone + '\'' +
                '}';
    }
}
