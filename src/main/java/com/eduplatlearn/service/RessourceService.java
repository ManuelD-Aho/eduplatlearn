package com.eduplatlearn.service;

import com.eduplatlearn.dto.ressource.*;

public interface RessourceService {
    RessourceResponseDTO getByLecon(Long leconId);
    RessourceResponseDTO create(Long leconId, RessourceCreateRequestDTO request);
    void delete(Long id);
}
