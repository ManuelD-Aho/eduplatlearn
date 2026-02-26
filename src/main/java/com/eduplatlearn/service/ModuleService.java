package com.eduplatlearn.service;

import com.eduplatlearn.dto.module.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ModuleService {
    ModuleResponseDTO getById(Long id);
    List<ModuleResponseDTO> getByCours(Long coursId);
    ModuleResponseDTO create(Long coursId, ModuleCreateRequestDTO request);
    ModuleResponseDTO update(Long id, ModuleUpdateRequestDTO request);
    void delete(Long id);
}
