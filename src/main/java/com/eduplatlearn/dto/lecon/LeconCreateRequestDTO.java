package com.eduplatlearn.dto.lecon;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record LeconCreateRequestDTO(
        @Schema(example = "Qu'est-ce que JPA ?")
        @NotBlank(message = "Le titre est obligatoire")
        @Size(min = 3, max = 100, message = "Le titre doit contenir entre 3 et 100 caractères")
        String titre,

        @Schema(example = "Présentation de la spécification JPA et son rôle dans la persistance Java")
        @Size(max = 2000, message = "Le résumé ne doit pas dépasser 2000 caractères")
        String resume,

        @Schema(example = "1")
        @NotNull(message = "L'ordre est obligatoire")
        @Min(value = 1, message = "L'ordre doit être au minimum 1")
        Integer ordre,

        @Schema(example = "45")
        @NotNull(message = "La durée en minutes est obligatoire")
        @Min(value = 1, message = "La durée doit être au minimum 1 minute")
        Integer dureeMinutes
) {}
