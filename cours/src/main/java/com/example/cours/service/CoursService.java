package com.example.cours.service;


import com.example.cours.dto.CoursDTO;

import org.springframework.stereotype.Service;

import java.util.List;

public interface CoursService {

    List<CoursDTO> getAllCours();

    CoursDTO getCoursById(Long id);

    CoursDTO createCours(CoursDTO coursDTO);
}
