package com.eduplatlearn.dto.ressource;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "DTO pour modifier une ressource vidéo")
public record VideoUpdateRequestDTO(
        @Schema(example = "Vidéo mise à jour")
        @NotBlank(message = "Le titre est obligatoire")
        @Size(min = 3, max = 100, message = "Le titre doit contenir entre 3 et 100 caractères")
        String titre,

        @Schema(example = "https://youtu.be/nouvelleurl")
        @NotBlank(message = "L'URL est obligatoire")
        String url,

        @Schema(example = "3600")
        @NotNull(message = "La durée est obligatoire")
        Integer dureeSecondes
) {}
