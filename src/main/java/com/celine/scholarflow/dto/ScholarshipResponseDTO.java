package com.celine.scholarflow.dto;

public record ScholarshipResponseDTO(

        Long id,
        String title,
        String university,
        String country,
        Double amount
) {
}