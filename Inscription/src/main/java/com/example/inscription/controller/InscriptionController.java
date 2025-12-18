package com.example.inscription.controller;


import com.example.inscription.dto.CoursDto;
import com.example.inscription.dto.EtudiantDto;
import com.example.inscription.dto.InscriptionDetailsDto;
import com.example.inscription.dto.InscriptionDto;
import com.example.inscription.service.InscriptionService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/inscription")
public class InscriptionController {

    @Autowired
    private InscriptionService inscriptionService;

    //get all
    @GetMapping("/all")
    public ResponseEntity<List<InscriptionDetailsDto>> getAllInscription() {
        List<InscriptionDetailsDto> inscriptionList = inscriptionService.getAllInscriptions();
        return ResponseEntity.ok(inscriptionList);
    }


    //get by id
    @GetMapping("/{id}")
    public ResponseEntity<InscriptionDto> getInscriptionById(@PathVariable Long id) {
        InscriptionDto inscription = inscriptionService.getInscriptionById(id);
        return ResponseEntity.ok(inscription);
    }

    // creation
    @PostMapping()
    public ResponseEntity<InscriptionDetailsDto> createInscription(@RequestBody InscriptionDto inscriptionDto) {
        InscriptionDetailsDto inscription = inscriptionService.createInscription(inscriptionDto);
        return ResponseEntity.ok(inscription);
    }


    // getAllEtudiantbyCours
    @GetMapping("/etudiant/{id}")
    public ResponseEntity<List<EtudiantDto>> getAllEtudiantbyCours(@PathVariable Long id) {
        List<EtudiantDto> etudiantList = inscriptionService.getAllEtudiantByCours(id);
        return ResponseEntity.ok(etudiantList);

    }


    // getAllCoursbyEtudiant
    @GetMapping("/cours/{id}")
    public ResponseEntity<List<CoursDto>> getAllCoursbyEtudiant(@PathVariable Long id) {
        List<CoursDto> coursList = inscriptionService.getAllCoursByEtudiant(id);
        return ResponseEntity.ok(coursList);
    }



    // Exception
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }

}
