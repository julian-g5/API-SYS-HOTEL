package com.hotel_las_americas.api.controllers;

import com.hotel_las_americas.api.Dtos.HabitacionDTO;
import com.hotel_las_americas.api.Entities.Habitacion;
import com.hotel_las_americas.api.services.HabitacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

@RestController
@RequestMapping("/habitacions")
public class HabitacionController {

    @Autowired
    private HabitacionService habitacionService;

    @GetMapping
    public ResponseEntity<List<Habitacion>> listarHabitacions() {
        List<Habitacion> habitacions = habitacionService.getHabitaciones();
        return ResponseEntity.ok(habitacions);
    }

    @GetMapping("getById/{id}")
    public ResponseEntity<HabitacionDTO> getById(@PathVariable String id) {
        Optional<Habitacion> habitacion = habitacionService.getById(id);
        if(habitacion.isEmpty()){
           return ResponseEntity.notFound().build();
        }else{
            Habitacion user= habitacion.get(); 
            HabitacionDTO nuevoHabitacion = HabitacionDTO.fromEntity(user);
            return ResponseEntity.ok(nuevoHabitacion);
        }
    }

    @PostMapping("/save")
    public ResponseEntity<HabitacionDTO> crearHabitacion(@RequestBody Habitacion habitacion) {
        HabitacionDTO nuevoHabitacion = HabitacionDTO.fromEntity(habitacion);
        return ResponseEntity.ok(nuevoHabitacion);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HabitacionDTO> actualizarHabitacion( @RequestBody Habitacion habitacion) {
        Habitacion habitacionActualizado;
        try {
            habitacionActualizado = habitacionService.save( habitacion);
            HabitacionDTO userDto= HabitacionDTO.fromEntity(habitacionActualizado); 
            return ResponseEntity.ok(userDto);
        } catch (Exception ex) {
           return ResponseEntity.badRequest().build();
        }
            
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarHabitacion(@PathVariable String id) {
        try {
            habitacionService.delete(id);
        } catch (Exception ex) {
             return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}