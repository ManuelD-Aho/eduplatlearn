package com.eduplatlearn.service;

import com.eduplatlearn.dto.ressource.*;

public interface RessourceService {
    RessourceResponseDTO getByLecon(Long leconId);
    void delete(Long id);
    void deleteByLecon(Long leconId);
    
    RessourceResponseDTO createVideo(Long leconId, VideoCreateRequestDTO request);
    RessourceResponseDTO createTexte(Long leconId, TexteCreateRequestDTO request);
    RessourceResponseDTO createFichier(Long leconId, FichierCreateRequestDTO request);
    
    RessourceResponseDTO updateVideoByLecon(Long leconId, VideoUpdateRequestDTO request);
    RessourceResponseDTO updateTexteByLecon(Long leconId, TexteUpdateRequestDTO request);
    RessourceResponseDTO updateFichierByLecon(Long leconId, FichierUpdateRequestDTO request);
}
