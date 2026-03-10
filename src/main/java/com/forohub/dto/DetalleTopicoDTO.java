package com.forohub.dto;

import com.forohub.domain.topico.Topico;
import java.time.LocalDateTime;

public record DetalleTopicoDTO(
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        String status,
        String autor,
        String curso
) {
    public DetalleTopicoDTO(Topico topico, String autor) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getStatus(),
                autor,
                topico.getCurso()
        );
    }
}
