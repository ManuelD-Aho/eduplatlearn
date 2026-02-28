package com.eduplatlearn.dto.ressource;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "DTO pour créer une ressource de type Vidéo")
public record VideoCreateRequestDTO(
        @Schema(example = "Vidéo d'introduction à JPA")
        @NotBlank(message = "Le titre est obligatoire")
        @Size(min = 3, max = 700, message = "Le titre doit contenir entre 3 et 700 caractères")
        String titre,

        @Schema(example = "https://youtu.be/paulemmanueltest")
        @NotBlank(message = "L'URL est obligatoire")
        String url,

        @Schema(example = "4600", description = "Durée en secondes")
        @NotNull(message = "La durée est obligatoire")
        Integer dureeSecondes
) {}
