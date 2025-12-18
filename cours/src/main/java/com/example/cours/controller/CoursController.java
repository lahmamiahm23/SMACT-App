package com.example.cours.controller;


import com.example.cours.dto.CoursDTO;
import com.example.cours.service.CoursService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cours")
@AllArgsConstructor
@RefreshScope
public class CoursController {

    @Autowired
    private CoursService coursService;



    @GetMapping("/all")
    public ResponseEntity<List<CoursDTO>> getAllCourses() {
        List<CoursDTO> coursList = coursService.getAllCours();
        return ResponseEntity.ok(coursList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CoursDTO> getCourseById(@PathVariable Long id) {
        CoursDTO cours = coursService.getCoursById(id);
        return ResponseEntity.ok(cours);
    }

    @PostMapping("/create")
    public ResponseEntity<CoursDTO> createCourse(@RequestBody CoursDTO coursDTO) {
        CoursDTO cours = coursService.createCours(coursDTO);
        return ResponseEntity.ok(cours);
    }
}
