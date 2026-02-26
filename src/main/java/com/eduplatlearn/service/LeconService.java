package com.eduplatlearn.service;

import com.eduplatlearn.dto.lecon.*;

import java.util.List;

public interface LeconService {
    LeconResponseDTO getById(Long id);
    List<LeconResponseDTO> getByModule(Long moduleId);
    LeconResponseDTO create(Long moduleId, LeconCreateRequestDTO request);
    LeconResponseDTO update(Long id, LeconUpdateRequestDTO request);
    void delete(Long id);
}
