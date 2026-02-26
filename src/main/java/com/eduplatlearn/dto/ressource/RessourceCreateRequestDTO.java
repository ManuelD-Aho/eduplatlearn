package com.eduplatlearn.dto.ressource;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RessourceCreateRequestDTO(
        @Schema(example = "Vidéo d'introduction à JPA")
        @NotBlank(message = "Le titre est obligatoire")
        @Size(min = 3, max = 100, message = "Le titre doit contenir entre 3 et 100 caractères")
        String titre,

        @Schema(example = "VIDEO", allowableValues = {"VIDEO", "TEXTE", "FICHIER"})
        @NotBlank(message = "Le type est obligatoire")
        String type,

        @Schema(example = "https://youtu.be/manueltest", description = "URL de la vidéo (requis si type = VIDEO)")
        String url,

        @Schema(example = "3600", description = "Durée en secondes (requis si type = VIDEO)")
        Integer dureeSecondes,

        @Schema(description = "Contenu textuel (requis si type = TEXTE)")
        String contenu,

        @Schema(example = "cours-jpa.pdf", description = "Nom du fichier (requis si type = FICHIER)")
        String nomFichier,

        @Schema(example = "/uploads/cours-jpa.pdf", description = "Chemin de stockage (requis si type = FICHIER)")
        String cheminStockage
) {}
