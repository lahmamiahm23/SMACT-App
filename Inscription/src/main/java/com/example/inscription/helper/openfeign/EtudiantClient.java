package com.example.inscription.helper.openfeign;

import com.example.inscription.dto.EtudiantDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name = "etudiant", url = "http://localhost:8080")
public interface EtudiantClient {

    @GetMapping("/api/etudiant/{id}")
    EtudiantDto getEtudiantById(@PathVariable("id") Long id);
}
