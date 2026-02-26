package com.eduplatlearn.service.impl;

import com.eduplatlearn.api.exception.ResourceNotFoundException;
import com.eduplatlearn.entity.Lecon;
import com.eduplatlearn.entity.Module;
import com.eduplatlearn.dto.lecon.LeconCreateRequestDTO;
import com.eduplatlearn.dto.lecon.LeconResponseDTO;
import com.eduplatlearn.dto.lecon.LeconUpdateRequestDTO;
import com.eduplatlearn.repository.LeconRepository;
import com.eduplatlearn.repository.ModuleRepository;
import com.eduplatlearn.service.LeconService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class LeconServiceImpl implements LeconService {

    private final LeconRepository leconRepository;
    private final ModuleRepository moduleRepository;

    public LeconServiceImpl(LeconRepository leconRepository,
                             ModuleRepository moduleRepository) {
        this.leconRepository = leconRepository;
        this.moduleRepository = moduleRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public LeconResponseDTO getById(Long id) {
        Lecon lecon = leconRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Leçon introuvable avec l'id " + id));
        return toResponse(lecon);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LeconResponseDTO> getByModule(Long moduleId) {
        if (!moduleRepository.existsById(moduleId)) {
            throw new ResourceNotFoundException("Module introuvable avec l'id " + moduleId);
        }
        return leconRepository.findAll().stream()
                .filter(l -> l.getModule().getId().equals(moduleId))
                .map(this::toResponse)
                .toList();
    }

    @Override
    public LeconResponseDTO create(Long moduleId, LeconCreateRequestDTO request) {
        if (request == null) {
            throw new IllegalArgumentException("Request body is required");
        }

        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new ResourceNotFoundException("Module introuvable avec l'id " + moduleId));

        Lecon lecon = new Lecon(
                request.titre(),
                request.resume(),
                request.ordre(),
                request.dureeMinutes()
        );
        lecon.setModule(module);

        Lecon saved = leconRepository.save(lecon);
        return toResponse(saved);
    }

    @Override
    public LeconResponseDTO update(Long id, LeconUpdateRequestDTO request) {
        if (request == null) {
            throw new IllegalArgumentException("Request body is required");
        }

        Lecon lecon = leconRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Leçon introuvable avec l'id " + id));

        lecon.setTitre(request.titre());
        lecon.setResume(request.resume());
        lecon.setOrdre(request.ordre());
        lecon.setDureeMinutes(request.dureeMinutes());

        Lecon saved = leconRepository.save(lecon);
        return toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        if (!leconRepository.existsById(id)) {
            throw new ResourceNotFoundException("Leçon introuvable avec l'id " + id);
        }
        leconRepository.deleteById(id);
    }

    // ----------------------
    // MAPPING (Service Layer)
    // ----------------------

    private LeconResponseDTO toResponse(Lecon lecon) {
        return new LeconResponseDTO(
                lecon.getId(),
                lecon.getTitre(),
                lecon.getResume(),
                lecon.getOrdre(),
                lecon.getDureeMinutes(),
                lecon.getModule() != null ? lecon.getModule().getId() : null,
                lecon.getCreatedAt(),
                lecon.getUpdatedAt()
        );
    }
}
