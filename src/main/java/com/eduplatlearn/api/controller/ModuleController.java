package com.eduplatlearn.api.controller;

import com.eduplatlearn.dto.module.ModuleCreateRequestDTO;
import com.eduplatlearn.dto.module.ModuleResponseDTO;
import com.eduplatlearn.dto.module.ModuleUpdateRequestDTO;
import com.eduplatlearn.service.ModuleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ModuleController {

    private final ModuleService moduleService;

    public ModuleController(ModuleService moduleService) {
        this.moduleService = moduleService;
    }

    @Operation(summary = "Consulter un module")
    @GetMapping("/modules/{id}")
    public ModuleResponseDTO getById(@PathVariable Long id) {
        return moduleService.getById(id);
    }

    @Operation(
            summary = "Lister les modules d'un cours",
            description = "Retourne la liste des modules associés à un cours"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des modules"),
            @ApiResponse(responseCode = "404", description = "Cours introuvable")
    })
    @GetMapping("/cours/{coursId}/modules")
    public List<ModuleResponseDTO> getByCours(@PathVariable Long coursId) {
        return moduleService.getByCours(coursId);
    }

    @Operation(summary = "Ajouter un module à un cours")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Module créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Cours introuvable")
    })
    @PostMapping("/cours/{coursId}/modules")
    @ResponseStatus(HttpStatus.CREATED)
    public ModuleResponseDTO create(@PathVariable Long coursId,
                                     @Valid @RequestBody ModuleCreateRequestDTO request) {
        return moduleService.create(coursId, request);
    }

    @Operation(summary = "Modifier un module")
    @PutMapping("/modules/{id}")
    public ModuleResponseDTO update(@PathVariable Long id,
                                     @Valid @RequestBody ModuleUpdateRequestDTO request) {
        return moduleService.update(id, request);
    }

    @Operation(summary = "Supprimer un module")
    @DeleteMapping("/modules/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        moduleService.delete(id);
    }
}
