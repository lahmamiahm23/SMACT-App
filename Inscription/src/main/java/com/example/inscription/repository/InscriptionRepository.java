package com.example.inscription.repository;

import com.example.inscription.entity.Inscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface InscriptionRepository extends JpaRepository<Inscription, Long> {

    List<Inscription> findByIdEtudiantAndIdCours(Long idEtudiant, Long idCours);

    List<Inscription> findByIdEtudiant(Long idEtudiant);
    List<Inscription> findByIdCours(Long idCours);
}
