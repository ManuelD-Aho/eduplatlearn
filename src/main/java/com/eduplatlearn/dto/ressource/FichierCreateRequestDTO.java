package com.eduplatlearn.dto.ressource;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "DTO pour créer une ressource de type Fichier")
public record FichierCreateRequestDTO(
        @Schema(example = "Support de cours JPA")
        @NotBlank(message = "Le titre est obligatoire")
        @Size(min = 3, max = 100, message = "Le titre doit contenir entre 3 et 100 caractères")
        String titre,

        @Schema(example = "cours-jpa.pdf")
        @NotBlank(message = "Le nom du fichier est obligatoire")
        String nomFichier,

        @Schema(example = "ressouces/uploads/cours-jpa.pdf")
        @NotBlank(message = "Le chemin est obligatoire")
        String cheminStockage
) {}
