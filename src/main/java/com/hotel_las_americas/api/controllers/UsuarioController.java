package com.hotel_las_americas.api.controllers;

import com.hotel_las_americas.api.Dtos.NewUserDto;
import com.hotel_las_americas.api.Dtos.UsuarioDTO;
import com.hotel_las_americas.api.Entities.Rol;
import com.hotel_las_americas.api.Entities.Usuario;
import com.hotel_las_americas.api.services.AuthService;
import com.hotel_las_americas.api.services.RolService;
import com.hotel_las_americas.api.services.UsuarioService;
import java.util.HashMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.catalina.connector.Response;
import org.springframework.http.HttpStatusCode;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;
    @Autowired
    RolService RolService;
    @Autowired
    AuthService AuthService;

    @GetMapping
    public ResponseEntity<List<Usuario>> listarUsuarios() {
        List<Usuario> usuarios = usuarioService.getUsuarios();
        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("getById/{id}")
    public ResponseEntity<UsuarioDTO> getById(@PathVariable UUID id) {
        Optional<Usuario> usuario = usuarioService.getById(id);
        if (usuario.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            Usuario user = usuario.get();
            UsuarioDTO nuevoUsuario = UsuarioDTO.fromEntity(user);
            return ResponseEntity.ok(nuevoUsuario);
        }
    }

    @PostMapping("/save/user")
    ResponseEntity<?> crearUser(@RequestBody NewUserDto usuario) {
        Map<String, Object> response = new HashMap<>();

        // Validación básica
        Map<String, String> errores = new HashMap<>();
        if (usuario.getUserName() == null || usuario.getUserName().trim().isEmpty()) {
            errores.put("userName", "El campo 'userName' es obligatorio.");
        }
        if (usuario.getPassword() == null) {
            errores.put("email", "El campo 'password' es obligatorio.");
        }

        if (!errores.isEmpty()) {
            response.put("success", false);
            response.put("message", "Error de validación.");
            response.put("errors", errores);
            return ResponseEntity.badRequest().body(response); // 400 Bad Request
        }

        try {
            AuthService.registerUser(usuario);

            response.put("success", true);
            response.put("message", "Usuario guardado correctamente.");
            response.put("data", usuario);
            return ResponseEntity.status(201).body(usuario); // 201 Created

        } catch (IllegalArgumentException e) {
            // Por ejemplo, email duplicado
            response.put("success", false);
            response.put("message", "El usereName ya está en uso.");
            return ResponseEntity.badRequest().body(response); // 400 Bad Request

        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Ocurrió un error inesperado al guardar el usuario.");
            return ResponseEntity.badRequest().body(response); // 500
        }
    }

    @PutMapping("update/{id}")
    public ResponseEntity<?> actualizarUsuario(@RequestBody Usuario usuario) {
        Map<String,Object> response = new HashMap<>();
        Optional<Usuario> byId = usuarioService.getById(usuario.getId());
        if (byId.isEmpty()) {
            
            return ResponseEntity.notFound().build();
        }
        try {
            Usuario usuarioActualizado = usuarioService.save(usuario);
            UsuarioDTO userDto = UsuarioDTO.fromEntity(usuarioActualizado);
            return ResponseEntity.ok(userDto);
        } catch (Exception ex) {
            return ResponseEntity.badRequest().build();
        }

    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable UUID id) {
        try {
            usuarioService.delete(id);
        } catch (Exception ex) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
