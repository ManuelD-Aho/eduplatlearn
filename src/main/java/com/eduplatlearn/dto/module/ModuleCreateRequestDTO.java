package com.eduplatlearn.dto.module;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ModuleCreateRequestDTO(
        @Schema(example = "Introduction à JPA")
        @NotBlank(message = "Le titre est obligatoire")
        @Size(min = 3, max = 100, message = "Le titre doit contenir entre 3 et 100 caractères")
        String titre,

        @Schema(example = "Découverte des concepts fondamentaux de JPA et Hibernate")
        @Size(max = 2000, message = "La description ne doit pas dépasser 2000 caractères")
        String description,

        @Schema(example = "1")
        @NotNull(message = "L'ordre est obligatoire")
        @Min(value = 1, message = "L'ordre doit être au minimum 1")
        Integer ordre
) {}
