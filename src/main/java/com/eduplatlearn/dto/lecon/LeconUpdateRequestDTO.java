package com.eduplatlearn.dto.lecon;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record LeconUpdateRequestDTO(
        @NotBlank(message = "Le titre est obligatoire")
        @Size(min = 3, max = 100)
        String titre,

        @Size(max = 2000)
        String resume,

        @NotNull(message = "L'ordre est obligatoire")
        @Min(value = 1)
        Integer ordre,

        @NotNull(message = "La durée en minutes est obligatoire")
        @Min(value = 1)
        Integer dureeMinutes
) {}
