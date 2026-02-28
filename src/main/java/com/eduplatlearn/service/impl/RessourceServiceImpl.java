package com.eduplatlearn.service.impl;

import com.eduplatlearn.api.exception.ResourceNotFoundException;
import com.eduplatlearn.entity.*;
import com.eduplatlearn.dto.ressource.*;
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
    public RessourceResponseDTO createVideo(Long leconId, VideoCreateRequestDTO request) {
        Lecon lecon = getLeconOrThrow(leconId);
        Video video = new Video(request.titre(), lecon, request.url(), request.dureeSecondes());
        return toResponse(ressourceRepository.save(video));
    }

    @Override
    public RessourceResponseDTO createTexte(Long leconId, TexteCreateRequestDTO request) {
        Lecon lecon = getLeconOrThrow(leconId);
        Texte texte = new Texte(request.titre(), lecon, request.contenu());
        return toResponse(ressourceRepository.save(texte));
    }

    @Override
    public RessourceResponseDTO createFichier(Long leconId, FichierCreateRequestDTO request) {
        Lecon lecon = getLeconOrThrow(leconId);
        Fichier fichier = new Fichier(request.titre(), lecon, request.nomFichier(), request.cheminStockage());
        return toResponse(ressourceRepository.save(fichier));
    }

    @Override
    public RessourceResponseDTO updateVideoByLecon(Long leconId, VideoUpdateRequestDTO request) {
        Lecon lecon = leconRepository.findById(leconId)
                .orElseThrow(() -> new ResourceNotFoundException("Leçon introuvable avec l'id " + leconId));
        
        Ressource ressource = lecon.getRessource();
        if (ressource == null) {
            throw new ResourceNotFoundException("Cette leçon n'a pas de ressource associée");
        }
        if (!(ressource instanceof Video video)) {
            throw new IllegalArgumentException("La ressource de cette leçon n'est pas une vidéo");
        }

        applyUpdate(video, request);
        return toResponse(ressourceRepository.save(video));
    }

    @Override
    public RessourceResponseDTO updateTexteByLecon(Long leconId, TexteUpdateRequestDTO request) {
        Lecon lecon = leconRepository.findById(leconId)
                .orElseThrow(() -> new ResourceNotFoundException("Leçon introuvable avec l'id " + leconId));
        
        Ressource ressource = lecon.getRessource();
        if (ressource == null) {
            throw new ResourceNotFoundException("Cette leçon n'a pas de ressource associée");
        }
        if (!(ressource instanceof Texte texte)) {
            throw new IllegalArgumentException("La ressource de cette leçon n'est pas un texte");
        }

        applyUpdate(texte, request);
        return toResponse(ressourceRepository.save(texte));
    }

    @Override
    public RessourceResponseDTO updateFichierByLecon(Long leconId, FichierUpdateRequestDTO request) {
        Lecon lecon = leconRepository.findById(leconId)
                .orElseThrow(() -> new ResourceNotFoundException("Leçon introuvable avec l'id " + leconId));
        
        Ressource ressource = lecon.getRessource();
        if (ressource == null) {
            throw new ResourceNotFoundException("Cette leçon n'a pas de ressource associée");
        }
        if (!(ressource instanceof Fichier fichier)) {
            throw new IllegalArgumentException("La ressource de cette leçon n'est pas un fichier");
        }

        applyUpdate(fichier, request);
        return toResponse(ressourceRepository.save(fichier));
    }

    @Override
    public void deleteByLecon(Long leconId) {
        Lecon lecon = leconRepository.findById(leconId)
                .orElseThrow(() -> new ResourceNotFoundException("Leçon introuvable avec l'id " + leconId));
        
        Ressource ressource = lecon.getRessource();
        if (ressource == null) {
            throw new ResourceNotFoundException("Cette leçon n'a pas de ressource à supprimer");
        }
        
        ressourceRepository.delete(ressource);
    }

    private Lecon getLeconOrThrow(Long leconId) {
        Lecon lecon = leconRepository.findById(leconId)
                .orElseThrow(() -> new ResourceNotFoundException("Leçon introuvable avec l'id " + leconId));
        if (lecon.getRessource() != null) {
            throw new IllegalArgumentException("Cette leçon possède déjà une ressource.");
        }
        return lecon;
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

    private void applyUpdate(Video video, VideoUpdateRequestDTO req) {
        video.setTitre(req.titre());
        video.setUrl(req.url());
        video.setDureeSecondes(req.dureeSecondes());
    }

    private void applyUpdate(Texte texte, TexteUpdateRequestDTO req) {
        texte.setTitre(req.titre());
        texte.setContenu(req.contenu());
    }

    private void applyUpdate(Fichier fichier, FichierUpdateRequestDTO req) {
        fichier.setTitre(req.titre());
        fichier.setNomFichier(req.nomFichier());
        fichier.setCheminStockage(req.cheminStockage());
    }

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
