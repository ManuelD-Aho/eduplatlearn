package com.eduplatlearn.dto.ressource;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "DTO pour modifier une ressource texte")
public record TexteUpdateRequestDTO(
        @Schema(example = "Titre mis à jour")
        @NotBlank(message = "Le titre est obligatoire")
        @Size(min = 3, max = 100, message = "Le titre doit contenir entre 3 et 100 caractères")
        String titre,

        @Schema(description = "Contenu textuel modifié")
        @NotBlank(message = "Le contenu est obligatoire")
        String contenu
) {}
