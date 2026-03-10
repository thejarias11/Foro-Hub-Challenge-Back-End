package com.forohub.controller;

import com.forohub.dto.RegistroTopicoDTO;
import com.forohub.dto.DetalleTopicoDTO;
import com.forohub.dto.ActualizarTopicoDTO;
import com.forohub.domain.topico.Topico;
import com.forohub.domain.usuario.Usuario;
import com.forohub.repository.TopicoRepository;
import com.forohub.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping
    @Transactional
    public ResponseEntity<?> crearTopico(@Valid @RequestBody RegistroTopicoDTO dto) {
        // Verificar si el usuario existe
        Optional<Usuario> usuario = usuarioRepository.findByEmail(dto.autor());
        if (usuario.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Usuario no encontrado"));
        }

        // Verificar duplicados
        if (topicoRepository.existsByTituloAndMensaje(dto.titulo(), dto.mensaje())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(new ErrorResponse("Ya existe un tópico con ese título y mensaje"));
        }

        Topico topico = new Topico();
        topico.setTitulo(dto.titulo());
        topico.setMensaje(dto.mensaje());
        topico.setAutorId(usuario.get().getId());
        topico.setCurso(dto.curso());
        topico.setStatus("ABIERTO");

        Topico topicoGuardado = topicoRepository.save(topico);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new DetalleTopicoDTO(topicoGuardado, dto.autor()));
    }

    @GetMapping
    public ResponseEntity<Page<DetalleTopicoDTO>> listarTopicos(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Topico> topicos = topicoRepository.findAll(pageable);

        Page<DetalleTopicoDTO> dtos = topicos.map(topico -> {
            Optional<Usuario> usuario = usuarioRepository.findById(topico.getAutorId());
            String nombreAutor = usuario.map(Usuario::getNombre).orElse("Desconocido");
            return new DetalleTopicoDTO(topico, nombreAutor);
        });

        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerTopico(@PathVariable Long id) {
        Optional<Topico> topico = topicoRepository.findById(id);
        if (topico.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Tópico no encontrado"));
        }

        Optional<Usuario> usuario = usuarioRepository.findById(topico.get().getAutorId());
        String nombreAutor = usuario.map(Usuario::getNombre).orElse("Desconocido");

        return ResponseEntity.ok(new DetalleTopicoDTO(topico.get(), nombreAutor));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<?> actualizarTopico(@PathVariable Long id, @Valid @RequestBody ActualizarTopicoDTO dto) {
        Optional<Topico> topico = topicoRepository.findById(id);
        if (topico.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Tópico no encontrado"));
        }

        topico.get().actualizar(dto.titulo(), dto.mensaje(), dto.curso());
        Topico topicoActualizado = topicoRepository.save(topico.get());

        Optional<Usuario> usuario = usuarioRepository.findById(topicoActualizado.getAutorId());
        String nombreAutor = usuario.map(Usuario::getNombre).orElse("Desconocido");

        return ResponseEntity.ok(new DetalleTopicoDTO(topicoActualizado, nombreAutor));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<?> eliminarTopico(@PathVariable Long id) {
        Optional<Topico> topico = topicoRepository.findById(id);
        if (topico.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Tópico no encontrado"));
        }

        topicoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/curso/{curso}")
    public ResponseEntity<Page<DetalleTopicoDTO>> listarPorCurso(
            @PathVariable String curso,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Topico> topicos = topicoRepository.findByCurso(curso, pageable);

        Page<DetalleTopicoDTO> dtos = topicos.map(topico -> {
            Optional<Usuario> usuario = usuarioRepository.findById(topico.getAutorId());
            String nombreAutor = usuario.map(Usuario::getNombre).orElse("Desconocido");
            return new DetalleTopicoDTO(topico, nombreAutor);
        });

        return ResponseEntity.ok(dtos);
    }

    record ErrorResponse(String mensaje) {}
}
