package com.celine.scholarflow.controller;

import com.celine.scholarflow.dto.ScholarshipRequestDTO;
import com.celine.scholarflow.dto.ScholarshipResponseDTO;
import com.celine.scholarflow.entity.Scholarship;
import com.celine.scholarflow.service.ScholarshipService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/scholarships")
@RequiredArgsConstructor
public class ScholarshipController {

    private final ScholarshipService scholarshipService;

    @PostMapping
    public ScholarshipResponseDTO create(
            @RequestBody @Valid ScholarshipRequestDTO dto
    ) {
        return scholarshipService.create(dto);
    }

    @GetMapping
    public List<ScholarshipResponseDTO> findAll() {
        return scholarshipService.findAll();
    }

    @GetMapping("/{id}")
    public ScholarshipResponseDTO findById(@PathVariable Long id) {
        return scholarshipService.findById(id);
    }

    @PutMapping("/{id}")
    public ScholarshipResponseDTO update(
            @PathVariable Long id,
            @RequestBody @Valid ScholarshipRequestDTO dto
    ) {
        return scholarshipService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        scholarshipService.delete(id);
    }
}