package com.eduplatlearn.api.controller;

import com.eduplatlearn.dto.ressource.*;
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

    @Operation(summary = "Créer une ressource vidéo pour une leçon")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Vidéo créée"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Leçon introuvable")
    })
    @PostMapping("/lecons/{leconId}/video")
    @ResponseStatus(HttpStatus.CREATED)
    public RessourceResponseDTO createVideo(@PathVariable Long leconId,
                                            @Valid @RequestBody VideoCreateRequestDTO request) {
        return ressourceService.createVideo(leconId, request);
    }

    @Operation(summary = "Créer une ressource texte pour une leçon")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Texte créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Leçon introuvable")
    })
    @PostMapping("/lecons/{leconId}/texte")
    @ResponseStatus(HttpStatus.CREATED)
    public RessourceResponseDTO createTexte(@PathVariable Long leconId,
                                            @Valid @RequestBody TexteCreateRequestDTO request) {
        return ressourceService.createTexte(leconId, request);
    }

    @Operation(summary = "Créer une ressource fichier pour une leçon")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Fichier créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Leçon introuvable")
    })
    @PostMapping("/lecons/{leconId}/fichier")
    @ResponseStatus(HttpStatus.CREATED)
    public RessourceResponseDTO createFichier(@PathVariable Long leconId,
                                              @Valid @RequestBody FichierCreateRequestDTO request) {
        return ressourceService.createFichier(leconId, request);
    }

    @Operation(summary = "Modifier la ressource vidéo d'une leçon")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vidéo modifiée"),
            @ApiResponse(responseCode = "400", description = "Données invalides ou la ressource n'est pas une vidéo"),
            @ApiResponse(responseCode = "404", description = "Leçon introuvable ou sans ressource")
    })
    @PutMapping("/lecons/{leconId}/video")
    public RessourceResponseDTO updateVideoByLecon(@PathVariable Long leconId,
                                                   @Valid @RequestBody VideoUpdateRequestDTO request) {
        return ressourceService.updateVideoByLecon(leconId, request);
    }

    @Operation(summary = "Modifier la ressource texte d'une leçon")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Texte modifié"),
            @ApiResponse(responseCode = "400", description = "Données invalides ou la ressource n'est pas un texte"),
            @ApiResponse(responseCode = "404", description = "Leçon introuvable ou sans ressource")
    })
    @PutMapping("/lecons/{leconId}/texte")
    public RessourceResponseDTO updateTexteByLecon(@PathVariable Long leconId,
                                                   @Valid @RequestBody TexteUpdateRequestDTO request) {
        return ressourceService.updateTexteByLecon(leconId, request);
    }

    @Operation(summary = "Modifier la ressource fichier d'une leçon")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Fichier modifié"),
            @ApiResponse(responseCode = "400", description = "Données invalides ou la ressource n'est pas un fichier"),
            @ApiResponse(responseCode = "404", description = "Leçon introuvable ou sans ressource")
    })
    @PutMapping("/lecons/{leconId}/fichier")
    public RessourceResponseDTO updateFichierByLecon(@PathVariable Long leconId,
                                                     @Valid @RequestBody FichierUpdateRequestDTO request) {
        return ressourceService.updateFichierByLecon(leconId, request);
    }

    @Operation(summary = "Supprimer la ressource d'une leçon")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Ressource supprimée"),
            @ApiResponse(responseCode = "404", description = "Leçon introuvable ou sans ressource")
    })
    @DeleteMapping("/lecons/{leconId}/ressource")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteByLecon(@PathVariable Long leconId) {
        ressourceService.deleteByLecon(leconId);
    }

    @Operation(summary = "Supprimer une ressource par son ID")
    @DeleteMapping("/ressources/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        ressourceService.delete(id);
    }
}
