package com.eduplatlearn.api.controller;

import com.eduplatlearn.dto.cours.CoursCreateRequestDTO;
import com.eduplatlearn.dto.cours.CoursResponseDTO;
import com.eduplatlearn.dto.cours.CoursUpdateRequestDTO;
import com.eduplatlearn.dto.enseignant.EnseignantResponseDTO;
import com.eduplatlearn.service.CoursService;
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
@RequestMapping("/api/cours")
public class CoursController {

    private final CoursService coursService;

    public CoursController(CoursService coursService) {
        this.coursService = coursService;
    }

    @Operation(
            summary = "Lister les cours",
            description = "Retourne la liste paginée des cours EduPlatLearn"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des cours"),
            @ApiResponse(responseCode = "400", description = "Paramètres invalides")
    })
    @GetMapping
    public Page<CoursResponseDTO> getAll(Pageable pageable) {
        return coursService.getAll(pageable);
    }

    @GetMapping("/{id}")
    public CoursResponseDTO getById(@PathVariable Long id) {
        return coursService.getById(id);
    }

    @Operation(summary = "Créer un cours")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Cours créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CoursResponseDTO create( @Valid @RequestBody CoursCreateRequestDTO request) {
        return coursService.create(request);
    }

    @PutMapping("/{id}")
    public CoursResponseDTO update(@Valid @PathVariable Long id,
                                   @RequestBody CoursUpdateRequestDTO request) {
        return coursService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        coursService.delete(id);
    }

    @Operation(
            summary = "Lister les enseignants d'un cours",
            description = "Retourne la liste des enseignants associés à un cours via la relation ManyToMany"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des enseignants du cours"),
            @ApiResponse(responseCode = "404", description = "Cours introuvable")
    })
    @GetMapping("/{id}/enseignants")
    public List<EnseignantResponseDTO> getEnseignants(@PathVariable Long id) {
        return coursService.getEnseignants(id);
    }
}

