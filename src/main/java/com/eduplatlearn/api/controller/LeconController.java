package com.eduplatlearn.api.controller;

import com.eduplatlearn.dto.lecon.LeconCreateRequestDTO;
import com.eduplatlearn.dto.lecon.LeconResponseDTO;
import com.eduplatlearn.dto.lecon.LeconUpdateRequestDTO;
import com.eduplatlearn.service.LeconService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class LeconController {

    private final LeconService leconService;

    public LeconController(LeconService leconService) {
        this.leconService = leconService;
    }

    @Operation(summary = "Consulter une leçon")
    @GetMapping("/lecons/{id}")
    public LeconResponseDTO getById(@PathVariable Long id) {
        return leconService.getById(id);
    }

    @Operation(
            summary = "Lister les leçons d'un module",
            description = "Retourne la liste des leçons associées à un module"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des leçons"),
            @ApiResponse(responseCode = "404", description = "Module introuvable")
    })
    @GetMapping("/modules/{moduleId}/lecons")
    public List<LeconResponseDTO> getByModule(@PathVariable Long moduleId) {
        return leconService.getByModule(moduleId);
    }

    @Operation(summary = "Ajouter une leçon à un module")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Leçon créée"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Module introuvable")
    })
    @PostMapping("/modules/{moduleId}/lecons")
    @ResponseStatus(HttpStatus.CREATED)
    public LeconResponseDTO create(@PathVariable Long moduleId,
                                    @Valid @RequestBody LeconCreateRequestDTO request) {
        return leconService.create(moduleId, request);
    }

    @Operation(summary = "Modifier une leçon")
    @PutMapping("/lecons/{id}")
    public LeconResponseDTO update(@PathVariable Long id,
                                    @Valid @RequestBody LeconUpdateRequestDTO request) {
        return leconService.update(id, request);
    }

    @Operation(summary = "Supprimer une leçon")
    @DeleteMapping("/lecons/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        leconService.delete(id);
    }
}
