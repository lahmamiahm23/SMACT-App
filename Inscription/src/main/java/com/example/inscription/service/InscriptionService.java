package com.example.inscription.service;

import com.example.inscription.dto.CoursDto;
import com.example.inscription.dto.EtudiantDto;
import com.example.inscription.dto.InscriptionDetailsDto;
import com.example.inscription.dto.InscriptionDto;

import java.util.List;

public interface InscriptionService {

    List<InscriptionDetailsDto> getAllInscriptions();

    InscriptionDto getInscriptionById(Long id);

    InscriptionDetailsDto createInscription(InscriptionDto inscriptionDto);

    List<EtudiantDto> getAllEtudiantByCours(Long id);

    List<CoursDto> getAllCoursByEtudiant(Long id);
}
