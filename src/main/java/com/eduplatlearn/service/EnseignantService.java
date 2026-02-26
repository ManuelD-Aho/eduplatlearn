package com.eduplatlearn.service;

import com.eduplatlearn.dto.enseignant.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface EnseignantService {
    Page<EnseignantResponseDTO> getAll(Pageable pageable);
    EnseignantResponseDTO getById(Long id);
    EnseignantResponseDTO create(EnseignantCreateRequestDTO request);
    EnseignantResponseDTO update(Long id, EnseignantUpdateRequestDTO request);
    void delete(Long id);


    List<Long> getCoursIds(Long enseignantId);
    void associerCours(Long enseignantId, Long coursId);
    void dissocierCours(Long enseignantId, Long coursId);
}
