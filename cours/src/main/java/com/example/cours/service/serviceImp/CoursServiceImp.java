package com.example.cours.service.serviceImp;

import com.example.cours.dto.CoursDTO;
import com.example.cours.entity.Cours;
import com.example.cours.mapper.CoursMapper;
import com.example.cours.repository.CoursRepository;
import com.example.cours.service.CoursService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CoursServiceImp implements CoursService {

    @Autowired
    private CoursRepository coursRepository;


    @Override
    public List<CoursDTO> getAllCours() {
        return coursRepository.findAll()
                .stream()
                .map(CoursMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CoursDTO getCoursById(Long id) {
        Cours cours = coursRepository.findById(id)
                                     .orElseThrow(() -> new RuntimeException("Cours not found"));
        return CoursMapper.toDTO(cours);
    }

    @Override
    public CoursDTO createCours(CoursDTO dto) {
        Cours cours = CoursMapper.toEntity(dto);
        Cours saved = coursRepository.save(cours);
        return CoursMapper.toDTO(saved);
    }




}
