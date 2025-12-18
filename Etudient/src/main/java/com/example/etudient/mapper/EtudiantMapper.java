package com.example.etudient.mapper;

import com.example.etudient.dto.EtudiantDTO;
import com.example.etudient.entity.Etudiant;

public class EtudiantMapper {

    // Conversion de l'entité vers le DTO
    public static EtudiantDTO toDTO(Etudiant etudiant) {
        if (etudiant == null) {
            return null;
        }

        EtudiantDTO dto = new EtudiantDTO();
        dto.setId(etudiant.getId());
        dto.setNom(etudiant.getNom());
        dto.setPrenom(etudiant.getPrenom());
        dto.setEmail(etudiant.getEmail());
        dto.setTelephone(etudiant.getTelephone());

        return dto;
    }

    // Conversion du DTO vers l'entité
    public static Etudiant toEntity(EtudiantDTO dto) {
        if (dto == null) {
            return null;
        }

        Etudiant etudiant = new Etudiant(
                dto.getNom(),
                dto.getPrenom(),
                dto.getEmail(),
                dto.getTelephone()
        );

        // Ne pas définir l'ID si il est auto-généré
        // etudiant.setId(dto.getId()); // à utiliser seulement si tu veux setter manuellement

        return etudiant;
    }
}
