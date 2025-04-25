package com.hotel_las_americas.api.controllers;

import com.hotel_las_americas.api.Dtos.HospedajeDTO;
import com.hotel_las_americas.api.Entities.Hospedaje;
import com.hotel_las_americas.api.services.HospedajeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

@RestController
@RequestMapping("/hospedajes")
public class HospedajeController {

    @Autowired
    private HospedajeService hospedajeService;

    @GetMapping
    public ResponseEntity<List<Hospedaje>> listarHospedajes() {
        List<Hospedaje> hospedajes = hospedajeService.getHospedajes();
        return ResponseEntity.ok(hospedajes);
    }

    @GetMapping("getById/{id}")
    public ResponseEntity<HospedajeDTO> getById(@PathVariable UUID id) {
        Optional<Hospedaje> hospedaje = hospedajeService.getById(id);
        if(hospedaje.isEmpty()){
           return ResponseEntity.notFound().build();
        }else{
            Hospedaje user= hospedaje.get(); 
            HospedajeDTO nuevoHospedaje = HospedajeDTO.fromEntity(user);
            return ResponseEntity.ok(nuevoHospedaje);
        }
    }

    @PostMapping("/save")
    public ResponseEntity<HospedajeDTO> crearHospedaje(@RequestBody Hospedaje hospedaje) {
        HospedajeDTO nuevoHospedaje = HospedajeDTO.fromEntity(hospedaje);
        return ResponseEntity.ok(nuevoHospedaje);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HospedajeDTO> actualizarHospedaje( @RequestBody Hospedaje hospedaje) {
        Hospedaje hospedajeActualizado;
        try {
            hospedajeActualizado = hospedajeService.save( hospedaje);
            HospedajeDTO userDto= HospedajeDTO.fromEntity(hospedajeActualizado); 
            return ResponseEntity.ok(userDto);
        } catch (Exception ex) {
           return ResponseEntity.badRequest().build();
        }
            
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarHospedaje(@PathVariable UUID id) {
        try {
            hospedajeService.delete(id);
        } catch (Exception ex) {
             return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}