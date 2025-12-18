package com.example.etudient.service.serviceImp;


import com.example.etudient.dto.EtudiantDTO;
import com.example.etudient.entity.Etudiant;
import com.example.etudient.mapper.EtudiantMapper;
import com.example.etudient.repository.EtudiantRepository;
import com.example.etudient.service.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ServiceImp implements EtudiantService {

    @Autowired
    private EtudiantRepository etudiantRepository;


    @Override
    public List<EtudiantDTO> getAllEtudiants() {
        List<Etudiant> etudiants = etudiantRepository.findAll();
        return etudiants.stream()
                .map(EtudiantMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EtudiantDTO getEtudiantById(Long id) {
        Etudiant etudiant = etudiantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Etudiant not found"));
        return EtudiantMapper.toDTO(etudiant);
    }

    @Override
    public EtudiantDTO createEtudiant(EtudiantDTO etudiantDTO) {
        Etudiant etudiant = EtudiantMapper.toEntity(etudiantDTO);
        Etudiant savedEtudiant = etudiantRepository.save(etudiant);
        return EtudiantMapper.toDTO(savedEtudiant);
    }
}

