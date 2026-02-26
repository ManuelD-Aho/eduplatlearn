package com.eduplatlearn.service.impl;

import com.eduplatlearn.api.exception.ResourceNotFoundException;
import com.eduplatlearn.entity.Cours;
import com.eduplatlearn.entity.Module;
import com.eduplatlearn.dto.module.ModuleCreateRequestDTO;
import com.eduplatlearn.dto.module.ModuleResponseDTO;
import com.eduplatlearn.dto.module.ModuleUpdateRequestDTO;
import com.eduplatlearn.repository.CoursRepository;
import com.eduplatlearn.repository.ModuleRepository;
import com.eduplatlearn.service.ModuleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ModuleServiceImpl implements ModuleService {

    private final ModuleRepository moduleRepository;
    private final CoursRepository coursRepository;

    public ModuleServiceImpl(ModuleRepository moduleRepository,
                              CoursRepository coursRepository) {
        this.moduleRepository = moduleRepository;
        this.coursRepository = coursRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public ModuleResponseDTO getById(Long id) {
        Module module = moduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Module introuvable avec l'id " + id));
        return toResponse(module);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ModuleResponseDTO> getByCours(Long coursId) {
        if (!coursRepository.existsById(coursId)) {
            throw new ResourceNotFoundException("Cours introuvable avec l'id " + coursId);
        }
        return moduleRepository.findAll().stream()
                .filter(m -> m.getCours().getId().equals(coursId))
                .map(this::toResponse)
                .toList();
    }

    @Override
    public ModuleResponseDTO create(Long coursId, ModuleCreateRequestDTO request) {
        if (request == null) {
            throw new IllegalArgumentException("Request body is required");
        }

        Cours cours = coursRepository.findById(coursId)
                .orElseThrow(() -> new ResourceNotFoundException("Cours introuvable avec l'id " + coursId));

        Module module = new Module(
                request.titre(),
                request.description(),
                request.ordre()
        );
        module.setCours(cours);

        Module saved = moduleRepository.save(module);
        return toResponse(saved);
    }

    @Override
    public ModuleResponseDTO update(Long id, ModuleUpdateRequestDTO request) {
        if (request == null) {
            throw new IllegalArgumentException("Request body is required");
        }

        Module module = moduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Module introuvable avec l'id " + id));

        module.setTitre(request.titre());
        module.setDescription(request.description());
        module.setOrdre(request.ordre());

        Module saved = moduleRepository.save(module);
        return toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        if (!moduleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Module introuvable avec l'id " + id);
        }
        moduleRepository.deleteById(id);
    }

    // ----------------------
    // MAPPING (Service Layer)
    // ----------------------

    private ModuleResponseDTO toResponse(Module module) {
        return new ModuleResponseDTO(
                module.getId(),
                module.getTitre(),
                module.getDescription(),
                module.getOrdre(),
                module.getCours().getId(),
                module.getCreatedAt(),
                module.getUpdatedAt()
        );
    }
}
