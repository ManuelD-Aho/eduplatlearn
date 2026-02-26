package com.eduplatlearn.api.controller;

import com.eduplatlearn.dto.ressource.RessourceCreateRequestDTO;
import com.eduplatlearn.dto.ressource.RessourceResponseDTO;
import com.eduplatlearn.service.RessourceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class RessourceController {

    private final RessourceService ressourceService;

    public RessourceController(RessourceService ressourceService) {
        this.ressourceService = ressourceService;
    }

    @Operation(
            summary = "Consulter la ressource d'une leçon",
            description = "Retourne la ressource pédagogique associée à une leçon (relation 1:1)"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Ressource trouvée"),
            @ApiResponse(responseCode = "404", description = "Leçon ou ressource introuvable")
    })
    @GetMapping("/lecons/{leconId}/ressource")
    public RessourceResponseDTO getByLecon(@PathVariable Long leconId) {
        return ressourceService.getByLecon(leconId);
    }

    @Operation(summary = "Créer une ressource pour une leçon")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Ressource créée"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Leçon introuvable")
    })
    @PostMapping("/lecons/{leconId}/ressource")
    @ResponseStatus(HttpStatus.CREATED)
    public RessourceResponseDTO create(@PathVariable Long leconId,
                                        @Valid @RequestBody RessourceCreateRequestDTO request) {
        return ressourceService.create(leconId, request);
    }

    @Operation(summary = "Supprimer une ressource")
    @DeleteMapping("/ressources/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        ressourceService.delete(id);
    }
}
