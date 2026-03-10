package com.forohub.dto;

import jakarta.validation.constraints.NotBlank;

public record ActualizarTopicoDTO(
        @NotBlank(message = "El título no puede estar vacío")
        String titulo,
        
        @NotBlank(message = "El mensaje no puede estar vacío")
        String mensaje,
        
        @NotBlank(message = "El curso no puede estar vacío")
        String curso
) {}
