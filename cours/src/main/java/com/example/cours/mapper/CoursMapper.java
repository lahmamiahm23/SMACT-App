package com.example.cours.mapper;

import com.example.cours.entity.Cours;
import com.example.cours.dto.CoursDTO;

public class CoursMapper {

    // Conversion de l'entité vers le DTO
    public static CoursDTO toDTO(Cours cours) {
        if (cours == null) {
            return null;
        }

        CoursDTO dto = new CoursDTO();
        dto.setId(cours.getId());
        dto.setNom(cours.getNom());
        dto.setDescription(cours.getDescription());
        dto.setDuree(cours.getDuree());

        return dto;
    }

    // Conversion du DTO vers l'entité
    public static Cours toEntity(CoursDTO dto) {
        if (dto == null) {
            return null;
        }

        // Utilisation du constructeur avec arguments de l'entité
        Cours cours = new Cours(
                dto.getNom(),
                dto.getDuree(),
                dto.getDescription()
        );

        // Ne pas setter l'ID si celui-ci est généré par la base
        // cours.setId(dto.getId()); // seulement si nécessaire et pas auto-généré

        return cours;
    }
}
