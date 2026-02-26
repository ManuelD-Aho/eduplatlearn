package com.eduplatlearn.api.controller;

import com.eduplatlearn.dto.enseignant.EnseignantCreateRequestDTO;
import com.eduplatlearn.dto.enseignant.EnseignantResponseDTO;
import com.eduplatlearn.dto.enseignant.EnseignantUpdateRequestDTO;
import com.eduplatlearn.service.EnseignantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enseignants")
public class EnseignantController {

    private final EnseignantService enseignantService;

    public EnseignantController(EnseignantService enseignantService) {
        this.enseignantService = enseignantService;
    }

    @Operation(
            summary = "Lister les enseignants",
            description = "Retourne la liste paginée des enseignants EduPlatLearn"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des enseignants"),
            @ApiResponse(responseCode = "400", description = "Paramètres invalides")
    })
    @GetMapping
    public Page<EnseignantResponseDTO> getAll(Pageable pageable) {
        return enseignantService.getAll(pageable);
    }

    @GetMapping("/{id}")
    public EnseignantResponseDTO getById(@PathVariable Long id) {
        return enseignantService.getById(id);
    }

    @Operation(summary = "Créer un enseignant")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Enseignant créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EnseignantResponseDTO create(@Valid @RequestBody EnseignantCreateRequestDTO request) {
        return enseignantService.create(request);
    }

    @PutMapping("/{id}")
    public EnseignantResponseDTO update(@PathVariable Long id, @Valid @RequestBody EnseignantUpdateRequestDTO request) {
        return enseignantService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        enseignantService.delete(id);
    }


    @Operation(summary = "Lister les cours d'un enseignant")
    @GetMapping("/{id}/cours")
    public List<Long> getCoursIds(@PathVariable Long id) {
        return enseignantService.getCoursIds(id);
    }

    @Operation(summary = "Associer un enseignant à un cours")
    @PostMapping("/{id}/cours/{coursId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void associerCours(@PathVariable Long id, @PathVariable Long coursId) {
        enseignantService.associerCours(id, coursId);
    }

    @Operation(summary = "Retirer un enseignant d'un cours")
    @DeleteMapping("/{id}/cours/{coursId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void dissocierCours(@PathVariable Long id, @PathVariable Long coursId) {
        enseignantService.dissocierCours(id, coursId);
    }
}
