package com.eduplatlearn.service;

import com.eduplatlearn.dto.cours.*;
import com.eduplatlearn.dto.enseignant.EnseignantResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CoursService {
    Page<CoursResponseDTO> getAll(Pageable pageable);
    CoursResponseDTO getById(Long id);
    CoursResponseDTO create(CoursCreateRequestDTO request);
    CoursResponseDTO update(Long id, CoursUpdateRequestDTO request);
    void delete(Long id);


    List<EnseignantResponseDTO> getEnseignants(Long coursId);
}