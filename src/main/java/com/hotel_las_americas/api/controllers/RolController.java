package com.hotel_las_americas.api.controllers;

import com.hotel_las_americas.api.Dtos.RolDTO;
import com.hotel_las_americas.api.Entities.Rol;
import com.hotel_las_americas.api.services.RolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

@RestController
@RequestMapping("/rols")
public class RolController {

    @Autowired
    private RolService rolService;

    @GetMapping
    public ResponseEntity<List<Rol>> listarRols() {
        List<Rol> rols = rolService.getRols();
        return ResponseEntity.ok(rols);
    }

    @GetMapping("getById/{id}")
    public ResponseEntity<RolDTO> getById(@PathVariable Integer id) {
        Optional<Rol> rol = rolService.getById(id);
        if(rol.isEmpty()){
           return ResponseEntity.notFound().build();
        }else{
            Rol user= rol.get(); 
            RolDTO nuevoRol = RolDTO.fromEntity(user);
            return ResponseEntity.ok(nuevoRol);
        }
    }

    @PostMapping("/save")
    public ResponseEntity<RolDTO> crearRol(@RequestBody Rol rol) {
        RolDTO nuevoRol = RolDTO.fromEntity(rol);
        return ResponseEntity.ok(nuevoRol);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RolDTO> actualizarRol( @RequestBody Rol rol) {
        Rol rolActualizado;
        try {
            rolActualizado = rolService.save( rol);
            RolDTO userDto= RolDTO.fromEntity(rolActualizado); 
            return ResponseEntity.ok(userDto);
        } catch (Exception ex) {
           return ResponseEntity.badRequest().build();
        }
            
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> eliminarRol(@PathVariable Integer id) {
        try {
            rolService.delete(id);
        } catch (Exception ex) {
             return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}