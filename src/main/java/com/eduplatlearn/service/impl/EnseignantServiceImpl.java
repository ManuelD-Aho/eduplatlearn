package com.eduplatlearn.service.impl;

import com.eduplatlearn.api.exception.ResourceNotFoundException;
import com.eduplatlearn.entity.Cours;
import com.eduplatlearn.entity.Enseignant;
import com.eduplatlearn.dto.enseignant.EnseignantCreateRequestDTO;
import com.eduplatlearn.dto.enseignant.EnseignantResponseDTO;
import com.eduplatlearn.dto.enseignant.EnseignantUpdateRequestDTO;
import com.eduplatlearn.repository.CoursRepository;
import com.eduplatlearn.repository.EnseignantRepository;
import com.eduplatlearn.service.EnseignantService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EnseignantServiceImpl implements EnseignantService {

    private final EnseignantRepository enseignantRepository;
    private final CoursRepository coursRepository;

    public EnseignantServiceImpl(EnseignantRepository enseignantRepository,
                                  CoursRepository coursRepository) {
        this.enseignantRepository = enseignantRepository;
        this.coursRepository = coursRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EnseignantResponseDTO> getAll(Pageable pageable) {
        return enseignantRepository.findAll(pageable)
                .map(this::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public EnseignantResponseDTO getById(Long id) {
        Enseignant enseignant = enseignantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enseignant introuvable avec l'id " + id));
        return toResponse(enseignant);
    }

    @Override
    public EnseignantResponseDTO create(EnseignantCreateRequestDTO request) {
        if (request == null) {
            throw new IllegalArgumentException("Request body is required");
        }

        Enseignant enseignant = new Enseignant(
                request.prenom(),
                request.nom(),
                request.email()
        );
        enseignant.setBio(request.bio());

        Enseignant saved = enseignantRepository.save(enseignant);
        return toResponse(saved);
    }

    @Override
    public EnseignantResponseDTO update(Long id, EnseignantUpdateRequestDTO request) {
        if (request == null) {
            throw new IllegalArgumentException("Request body is required");
        }

        Enseignant enseignant = enseignantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enseignant introuvable avec l'id " + id));

        enseignant.setPrenom(request.prenom());
        enseignant.setNom(request.nom());
        enseignant.setEmail(request.email());
        enseignant.setBio(request.bio());

        Enseignant saved = enseignantRepository.save(enseignant);
        return toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        if (!enseignantRepository.existsById(id)) {
            throw new ResourceNotFoundException("Enseignant introuvable avec l'id " + id);
        }
        enseignantRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Long> getCoursIds(Long enseignantId) {
        Enseignant enseignant = enseignantRepository.findById(enseignantId)
                .orElseThrow(() -> new ResourceNotFoundException("Enseignant introuvable avec l'id " + enseignantId));
        return enseignant.getCours().stream()
                .map(Cours::getId)
                .toList();
    }

    @Override
    public void associerCours(Long enseignantId, Long coursId) {
        Enseignant enseignant = enseignantRepository.findById(enseignantId)
                .orElseThrow(() -> new ResourceNotFoundException("Enseignant introuvable avec l'id " + enseignantId));
        Cours cours = coursRepository.findById(coursId)
                .orElseThrow(() -> new ResourceNotFoundException("Cours introuvable avec l'id " + coursId));

        enseignant.getCours().add(cours);
        enseignantRepository.save(enseignant);
    }

    @Override
    public void dissocierCours(Long enseignantId, Long coursId) {
        Enseignant enseignant = enseignantRepository.findById(enseignantId)
                .orElseThrow(() -> new ResourceNotFoundException("Enseignant introuvable avec l'id " + enseignantId));

        enseignant.getCours().removeIf(c -> c.getId().equals(coursId));
        enseignantRepository.save(enseignant);
    }

    // ----------------------
    // MAPPING (Service Layer)
    // ----------------------

    private EnseignantResponseDTO toResponse(Enseignant enseignant) {
        return new EnseignantResponseDTO(
                enseignant.getId(),
                enseignant.getPrenom(),
                enseignant.getNom(),
                enseignant.getEmail(),
                enseignant.getBio(),
                enseignant.getCreatedAt(),
                enseignant.getUpdatedAt()
        );
    }
}
