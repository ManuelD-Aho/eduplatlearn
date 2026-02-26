package com.eduplatlearn.dto.enseignant;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EnseignantUpdateRequestDTO(
        @NotBlank(message = "Le prénom est obligatoire")
        @Size(min = 2, max = 50)
        String prenom,

        @NotBlank(message = "Le nom est obligatoire")
        @Size(min = 2, max = 50)
        String nom,

        @NotBlank(message = "L'email est obligatoire")
        @Email(message = "L'email doit être valide")
        String email,

        @Size(max = 1000)
        String bio
) {}
