package com.eduplatlearn.dto.ressource;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "DTO pour créer une ressource de type Texte")
public record TexteCreateRequestDTO(
        @Schema(example = "Introduction à JPA")
        @NotBlank(message = "Le titre est obligatoire")
        @Size(min = 3, max = 500, message = "Le titre doit contenir entre 3 et 500 caractères")
        String titre,

        @Schema(description = "Contenu textuel de la leçon")
        @NotBlank(message = "Le contenu est obligatoire")
        String contenu
) {}
