package com.example.inscription.mapper;

import com.example.inscription.dto.CoursDto;
import com.example.inscription.dto.EtudiantDto;
import com.example.inscription.dto.InscriptionDetailsDto;
import com.example.inscription.dto.InscriptionDto;
import com.example.inscription.entity.Inscription;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

public class InscriptionMapper {

    // Convertit une entité Inscription en InscriptionDto
    public static InscriptionDto toDTO(Inscription inscription) {
        if (inscription == null) return null;

        InscriptionDto dto = new InscriptionDto();
        dto.setId(inscription.getId());
        dto.setIdEtudiant(inscription.getIdEtudiant());
        dto.setIdCours(inscription.getIdCours());

        // Conversion LocalDate → Date
        if (inscription.getDateInscription() != null) {
            dto.setDateInscription(Date.from(
                    inscription.getDateInscription().atStartOfDay(ZoneId.systemDefault()).toInstant()
            ));
        }

        return dto;
    }

    // Convertit un DTO InscriptionDto en entité Inscription
    public static Inscription toEntity(InscriptionDto dto) {
        if (dto == null) return null;

        Inscription inscription = new Inscription();
        inscription.setId(dto.getId());
        inscription.setIdEtudiant(dto.getIdEtudiant());
        inscription.setIdCours(dto.getIdCours());

        // Conversion Date → LocalDate
        if (dto.getDateInscription() != null) {
            inscription.setDateInscription(
                    dto.getDateInscription().toInstant()
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate()
            );
        } else {
            inscription.setDateInscription(LocalDate.now());
        }

        return inscription;
    }

    // Crée un DTO détaillé combinant l'inscription, l'étudiant et le cours
    public static InscriptionDetailsDto toDetailsDto(Long inscriptionId, EtudiantDto etudiantDto, CoursDto coursDto) {
        if (inscriptionId == null || etudiantDto == null || coursDto == null) return null;

        return new InscriptionDetailsDto(inscriptionId, etudiantDto, coursDto);
    }
}
