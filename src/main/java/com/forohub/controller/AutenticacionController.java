package com.forohub.controller;

import com.forohub.dto.CredencialesDTO;
import com.forohub.dto.TokenDTO;
import com.forohub.domain.usuario.Usuario;
import com.forohub.repository.UsuarioRepository;
import com.forohub.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping
    public ResponseEntity<?> autenticar(@Valid @RequestBody CredencialesDTO credenciales) {
        Optional<Usuario> usuario = usuarioRepository.findByEmail(credenciales.email());

        if (usuario.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse("Credenciales inválidas"));
        }

        if (!passwordEncoder.matches(credenciales.password(), usuario.get().getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse("Credenciales inválidas"));
        }

        String token = tokenService.generarToken(usuario.get());
        return ResponseEntity.ok(new TokenDTO(token));
    }

    record ErrorResponse(String mensaje) {}
}
