package com.eduplatlearn.dto.ressource;

import java.time.LocalDateTime;

public record RessourceResponseDTO(
        Long id,
        String titre,
        String type,
        Long leconId,
        String url,
        Integer dureeSecondes,
        String contenu,
        String nomFichier,
        String cheminStockage,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
