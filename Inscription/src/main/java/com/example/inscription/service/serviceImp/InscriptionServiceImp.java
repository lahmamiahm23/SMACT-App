package com.example.inscription.service.serviceImp;

import com.example.inscription.dto.CoursDto;
import com.example.inscription.dto.EtudiantDto;
import com.example.inscription.dto.InscriptionDetailsDto;
import com.example.inscription.dto.InscriptionDto;
import com.example.inscription.entity.Inscription;
import com.example.inscription.helper.openfeign.CoursClient;
import com.example.inscription.helper.openfeign.EtudiantClient;
import com.example.inscription.mapper.InscriptionMapper;
import com.example.inscription.repository.InscriptionRepository;
import com.example.inscription.service.InscriptionService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InscriptionServiceImp implements InscriptionService {

    @Autowired
    private InscriptionRepository inscriptionRepository;

    @Autowired
    private EtudiantClient etudiantClient;

    @Autowired
    private CoursClient coursClient;

    @CircuitBreaker(name = "${spring.application.name}", fallbackMethod = "getCoursFallback")
    public CoursDto getCoursByIdWithCircuitBreaker(Long id) {
        return coursClient.getCoursById(id);
    }

    @Override
    public List<InscriptionDetailsDto> getAllInscriptions() {
        List<Inscription> inscriptions = inscriptionRepository.findAll();
        return inscriptions.stream()
                .map(inscription -> {
                    EtudiantDto etudiantDto = etudiantClient.getEtudiantById(inscription.getIdEtudiant());
                    CoursDto coursDto = getCoursByIdWithCircuitBreaker(inscription.getIdCours());
                    return InscriptionMapper.toDetailsDto(inscription.getId(), etudiantDto, coursDto);
                })
                .collect(Collectors.toList());
    }

    public CoursDto getCoursFallback(Long idCours, Throwable throwable) {
        return new CoursDto(idCours, "Fallback Course", "Description unavailable", 0);
    }

    @Override
    public InscriptionDto getInscriptionById(Long id) {
        Inscription inscription = inscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inscription not found"));
        return InscriptionMapper.toDTO(inscription);
    }

    @Override
    public InscriptionDetailsDto createInscription(InscriptionDto inscriptionDto) {
        Inscription inscription = InscriptionMapper.toEntity(inscriptionDto);

        // Vérifie si l'étudiant est déjà inscrit au cours
        if (!inscriptionRepository.findByIdEtudiantAndIdCours(inscriptionDto.getIdEtudiant(), inscriptionDto.getIdCours()).isEmpty()) {
            throw new RuntimeException("Student already registered in the course");
        }

        Inscription savedInscription = inscriptionRepository.save(inscription);
        EtudiantDto etudiantDto = etudiantClient.getEtudiantById(inscriptionDto.getIdEtudiant());
        CoursDto coursDto = coursClient.getCoursById(inscriptionDto.getIdCours());

        return InscriptionMapper.toDetailsDto(savedInscription.getId(), etudiantDto, coursDto);
    }

    @Override
    public List<EtudiantDto> getAllEtudiantByCours(Long idCours) {
        return inscriptionRepository.findByIdCours(idCours).stream()
                .map(inscription -> etudiantClient.getEtudiantById(inscription.getIdEtudiant()))
                .collect(Collectors.toList());
    }

    @Override
    @CircuitBreaker(name = "${spring.application.name}", fallbackMethod = "getAllCoursByEtudiantFallback")
    public List<CoursDto> getAllCoursByEtudiant(Long idEtudiant) {
        return inscriptionRepository.findByIdEtudiant(idEtudiant).stream()
                .map(inscription -> coursClient.getCoursById(inscription.getIdCours()))
                .collect(Collectors.toList());
    }

    public List<CoursDto> getAllCoursByEtudiantFallback(Long idEtudiant, Throwable throwable) {
        return List.of(new CoursDto(0L, "Fallback Course", "Description unavailable", 0));
    }
}
