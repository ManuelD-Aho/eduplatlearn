package com.eduplatlearn.dto.module;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ModuleUpdateRequestDTO(
        @NotBlank(message = "Le titre est obligatoire")
        @Size(min = 3, max = 100)
        String titre,

        @Size(max = 2000)
        String description,

        @NotNull(message = "L'ordre est obligatoire")
        @Min(value = 1)
        Integer ordre
) {}
