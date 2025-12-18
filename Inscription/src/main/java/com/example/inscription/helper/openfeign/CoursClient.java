package com.example.inscription.helper.openfeign;

import com.example.inscription.dto.CoursDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "cours", url = "http://localhost:8081")
public interface CoursClient {

    @GetMapping("/api/cours/{id}")
    CoursDto getCoursById(@PathVariable("id") Long id);
}
