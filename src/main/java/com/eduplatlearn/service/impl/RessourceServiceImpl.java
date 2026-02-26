package com.eduplatlearn.service.impl;

import com.eduplatlearn.api.exception.ResourceNotFoundException;
import com.eduplatlearn.entity.*;
import com.eduplatlearn.dto.ressource.RessourceCreateRequestDTO;
import com.eduplatlearn.dto.ressource.RessourceResponseDTO;
import com.eduplatlearn.repository.LeconRepository;
import com.eduplatlearn.repository.RessourceRepository;
import com.eduplatlearn.service.RessourceService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RessourceServiceImpl implements RessourceService {

    private final RessourceRepository ressourceRepository;
    private final LeconRepository leconRepository;

    public RessourceServiceImpl(RessourceRepository ressourceRepository,
                                 LeconRepository leconRepository) {
        this.ressourceRepository = ressourceRepository;
        this.leconRepository = leconRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public RessourceResponseDTO getByLecon(Long leconId) {
        Lecon lecon = leconRepository.findById(leconId)
                .orElseThrow(() -> new ResourceNotFoundException("Leçon introuvable avec l'id " + leconId));

        Ressource ressource = lecon.getRessource();
        if (ressource == null) {
            throw new ResourceNotFoundException("Aucune ressource associée à la leçon " + leconId);
        }
        return toResponse(ressource);
    }

    @Override
    public RessourceResponseDTO create(Long leconId, RessourceCreateRequestDTO request) {
        if (request == null) {
            throw new IllegalArgumentException("Request body is required");
        }

        Lecon lecon = leconRepository.findById(leconId)
                .orElseThrow(() -> new ResourceNotFoundException("Leçon introuvable avec l'id " + leconId));

        Ressource ressource;
        switch (request.type().toUpperCase()) {
            case "VIDEO" -> {
                if (request.url() == null || request.url().isBlank()) {
                    throw new IllegalArgumentException("L'URL est obligatoire pour une vidéo");
                }
                if (request.dureeSecondes() == null) {
                    throw new IllegalArgumentException("La durée est obligatoire pour une vidéo");
                }
                ressource = new Video(request.titre(), lecon, request.url(), request.dureeSecondes());
            }
            case "TEXTE" -> {
                if (request.contenu() == null || request.contenu().isBlank()) {
                    throw new IllegalArgumentException("Le contenu est obligatoire pour un texte");
                }
                ressource = new Texte(request.titre(), lecon, request.contenu());
            }
            case "FICHIER" -> {
                if (request.nomFichier() == null || request.nomFichier().isBlank()) {
                    throw new IllegalArgumentException("Le nom de fichier est obligatoire");
                }
                if (request.cheminStockage() == null || request.cheminStockage().isBlank()) {
                    throw new IllegalArgumentException("Le chemin de stockage est obligatoire");
                }
                ressource = new Fichier(request.titre(), lecon, request.nomFichier(), request.cheminStockage());
            }
            default -> throw new IllegalArgumentException("Type de ressource invalide : " + request.type()
                    + ". Types acceptés : VIDEO, TEXTE, FICHIER");
        }

        Ressource saved = ressourceRepository.save(ressource);
        return toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        if (!ressourceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Ressource introuvable avec l'id " + id);
        }
        ressourceRepository.deleteById(id);
    }

    // ----------------------
    // MAPPING (Service Layer)
    // ----------------------

    private RessourceResponseDTO toResponse(Ressource ressource) {
        String type;
        String url = null;
        Integer dureeSecondes = null;
        String contenu = null;
        String nomFichier = null;
        String cheminStockage = null;

        if (ressource instanceof Video video) {
            type = "VIDEO";
            url = video.getUrl();
            dureeSecondes = video.getDureeSecondes();
        } else if (ressource instanceof Texte texte) {
            type = "TEXTE";
            contenu = texte.getContenu();
        } else if (ressource instanceof Fichier fichier) {
            type = "FICHIER";
            nomFichier = fichier.getNomFichier();
            cheminStockage = fichier.getCheminStockage();
        } else {
            type = "INCONNU";
        }

        return new RessourceResponseDTO(
                ressource.getId(),
                ressource.getTitre(),
                type,
                ressource.getLecon() != null ? ressource.getLecon().getId() : null,
                url,
                dureeSecondes,
                contenu,
                nomFichier,
                cheminStockage,
                ressource.getCreatedAt(),
                ressource.getUpdatedAt()
        );
    }
}
