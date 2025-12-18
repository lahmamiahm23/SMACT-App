package com.example.etudient.service;

import com.example.etudient.dto.EtudiantDTO;

import java.util.List;

public interface EtudiantService {

    List<EtudiantDTO> getAllEtudiants();
    EtudiantDTO getEtudiantById(Long id);
    EtudiantDTO createEtudiant(EtudiantDTO etudiantDTO);

}
