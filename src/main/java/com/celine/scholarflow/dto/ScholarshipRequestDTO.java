package com.celine.scholarflow.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ScholarshipRequestDTO(

        @NotBlank(message = "Titulo é obrigatório")
        String title,

        @NotBlank(message = "Universidade é obrigatória")
        String university,

        @NotBlank(message = "País é obrigatório")
        String country,

        @NotNull(message = "Valor é obrigatório")
        Double amount
) {
}