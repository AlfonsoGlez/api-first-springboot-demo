package com.agh.api.api_usuarios.controller;

import com.agh.api.api_usuarios.dto.UsuarioDTO;
import com.agh.api.api_usuarios.exception.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/usuarios")
public class UsuarioController {

    @GetMapping("/{id}")
    public ResponseEntity<?> getUsuarioById(@PathVariable Integer id) {

        if (id == 1) {
            UsuarioDTO usuario = new UsuarioDTO();
            usuario.setId(1);
            usuario.setNombre("Alfonso");
            usuario.setEmail("alfonso@email.com");

            return ResponseEntity.ok(usuario);
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse("USER_NOT_FOUND", "Usuario no encontrado"));
    }

    @PostMapping
    public ResponseEntity<Void> createUsuario(@RequestBody UsuarioDTO usuario) {
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}