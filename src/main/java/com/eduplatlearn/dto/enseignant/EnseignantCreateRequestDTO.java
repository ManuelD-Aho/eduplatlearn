package com.eduplatlearn.dto.enseignant;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EnseignantCreateRequestDTO(
        @Schema(example = "Marc")
        @NotBlank(message = "Le prénom est obligatoire")
        @Size(min = 2, max = 50, message = "Le prénom doit contenir entre 2 et 50 caractères")
        String prenom,

        @Schema(example = "TSIVANYO")
        @NotBlank(message = "Le nom est obligatoire")
        @Size(min = 2, max = 50, message = "Le nom doit contenir entre 2 et 50 caractères")
        String nom,

        @Schema(example = "marctsivanyo@gmail.com")
        @NotBlank(message = "L'email est obligatoire")
        @Email(message = "L'email doit être valide")
        String email,

        @Schema(example = "Full Stack Developer, @MasterSolut")
        @Size(max = 1000, message = "La bio ne doit pas dépasser 1000 caractères")
        String bio
) {}
