package com.hotel_las_americas.api.controllers;

import com.hotel_las_americas.api.Dtos.UsuarioDTO;
import com.hotel_las_americas.api.Entities.Usuario;
import com.hotel_las_americas.api.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<List<Usuario>> listarUsuarios() {
        List<Usuario> usuarios = usuarioService.getUsuarios();
        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("getById/{id}")
    public ResponseEntity<UsuarioDTO> getById(@PathVariable UUID id) {
        Optional<Usuario> usuario = usuarioService.getById(id);
        if(usuario.isEmpty()){
           return ResponseEntity.notFound().build();
        }else{
            Usuario user= usuario.get(); 
            UsuarioDTO nuevoUsuario = UsuarioDTO.fromEntity(user);
            return ResponseEntity.ok(nuevoUsuario);
        }
    }

    @PostMapping("/save")
    public ResponseEntity<UsuarioDTO> crearUsuario(@RequestBody Usuario usuario) {
        UsuarioDTO nuevoUsuario = UsuarioDTO.fromEntity(usuario);
        return ResponseEntity.ok(nuevoUsuario);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDTO> actualizarUsuario( @RequestBody Usuario usuario) {
        Usuario usuarioActualizado;
        try {
            usuarioActualizado = usuarioService.save( usuario);
            UsuarioDTO userDto= UsuarioDTO.fromEntity(usuarioActualizado); 
            return ResponseEntity.ok(userDto);
        } catch (Exception ex) {
           return ResponseEntity.badRequest().build();
        }
            
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable UUID id) {
        try {
            usuarioService.delete(id);
        } catch (Exception ex) {
             return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}