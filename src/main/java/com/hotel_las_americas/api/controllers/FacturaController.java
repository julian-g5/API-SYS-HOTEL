package com.hotel_las_americas.api.controllers;

import com.hotel_las_americas.api.Dtos.FacturaDTO;
import com.hotel_las_americas.api.Entities.Factura;
import com.hotel_las_americas.api.services.FacturaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

@RestController
@RequestMapping("/facturas")
public class FacturaController {

    @Autowired
    private FacturaService facturaService;

    @GetMapping
    public ResponseEntity<List<Factura>> listarFacturas() {
        List<Factura> facturas = facturaService.getFacturas();
        return ResponseEntity.ok(facturas);
    }

    @GetMapping("getById/{id}")
    public ResponseEntity<FacturaDTO> getById(@PathVariable UUID id) {
        Optional<Factura> factura = facturaService.getById(id);
        if(factura.isEmpty()){
           return ResponseEntity.notFound().build();
        }else{
            Factura user= factura.get(); 
            FacturaDTO nuevoFactura = FacturaDTO.fromEntity(user);
            return ResponseEntity.ok(nuevoFactura);
        }
    }

    @PostMapping("/save")
    public ResponseEntity<FacturaDTO> crearFactura(@RequestBody Factura factura) {
        FacturaDTO nuevoFactura = FacturaDTO.fromEntity(factura);
        return ResponseEntity.ok(nuevoFactura);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FacturaDTO> actualizarFactura( @RequestBody Factura factura) {
        Factura facturaActualizado;
        try {
            facturaActualizado = facturaService.save( factura);
            FacturaDTO userDto= FacturaDTO.fromEntity(facturaActualizado); 
            return ResponseEntity.ok(userDto);
        } catch (Exception ex) {
           return ResponseEntity.badRequest().build();
        }
            
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarFactura(@PathVariable UUID id) {
        try {
            facturaService.delete(id);
        } catch (Exception ex) {
             return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}