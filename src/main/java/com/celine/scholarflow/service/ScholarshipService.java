package com.celine.scholarflow.service;

import com.celine.scholarflow.dto.ScholarshipRequestDTO;
import com.celine.scholarflow.dto.ScholarshipResponseDTO;
import com.celine.scholarflow.entity.Scholarship;
import com.celine.scholarflow.repository.ScholarshipRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScholarshipService {

    private final ScholarshipRepository scholarshipRepository;

    public ScholarshipResponseDTO create(ScholarshipRequestDTO dto) {

        Scholarship scholarship = new Scholarship();

        scholarship.setTitle(dto.title());
        scholarship.setUniversity(dto.university());
        scholarship.setCountry(dto.country());
        scholarship.setAmount(dto.amount());

        Scholarship saved = scholarshipRepository.save(scholarship);

        return toDTO(saved);
    }

    public List<ScholarshipResponseDTO> findAll() {

        return scholarshipRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public ScholarshipResponseDTO findById(Long id) {

        Scholarship scholarship = scholarshipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bolsa não encontrada"));

        return toDTO(scholarship);
    }

    public ScholarshipResponseDTO update(Long id, ScholarshipRequestDTO dto) {

        Scholarship scholarship = scholarshipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bolsa não encontrada"));

        scholarship.setTitle(dto.title());
        scholarship.setUniversity(dto.university());
        scholarship.setCountry(dto.country());
        scholarship.setAmount(dto.amount());

        Scholarship updated = scholarshipRepository.save(scholarship);

        return toDTO(updated);
    }

    public void delete(Long id) {
        scholarshipRepository.deleteById(id);
    }

    private ScholarshipResponseDTO toDTO(Scholarship scholarship) {

        return new ScholarshipResponseDTO(
                scholarship.getId(),
                scholarship.getTitle(),
                scholarship.getUniversity(),
                scholarship.getCountry(),
                scholarship.getAmount()
        );
    }
}