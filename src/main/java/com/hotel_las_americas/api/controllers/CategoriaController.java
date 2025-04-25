package com.hotel_las_americas.api.controllers;

import com.hotel_las_americas.api.Dtos.CategoriaDTO;
import com.hotel_las_americas.api.Entities.Categoria;
import com.hotel_las_americas.api.services.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public ResponseEntity<List<Categoria>> listarCategorias() {
        List<Categoria> categorias = categoriaService.getCategorias();
        return ResponseEntity.ok(categorias);
    }

    @GetMapping("getById/{id}")
    public ResponseEntity<CategoriaDTO> getById(@PathVariable Integer id) {
        Optional<Categoria> categoria = categoriaService.getById(id);
        if(categoria.isEmpty()){
           return ResponseEntity.notFound().build();
        }else{
            Categoria user= categoria.get(); 
            CategoriaDTO nuevoCategoria = CategoriaDTO.fromEntity(user);
            return ResponseEntity.ok(nuevoCategoria);
        }
    }

    @PostMapping("/save")
    public ResponseEntity<CategoriaDTO> crearCategoria(@RequestBody Categoria categoria) {
        CategoriaDTO nuevoCategoria = CategoriaDTO.fromEntity(categoria);
        return ResponseEntity.ok(nuevoCategoria);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaDTO> actualizarCategoria( @RequestBody Categoria categoria) {
        Categoria categoriaActualizado;
        try {
            categoriaActualizado = categoriaService.save( categoria);
            CategoriaDTO userDto= CategoriaDTO.fromEntity(categoriaActualizado); 
            return ResponseEntity.ok(userDto);
        } catch (Exception ex) {
           return ResponseEntity.badRequest().build();
        }
            
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCategoria(@PathVariable Integer id) {
        try {
            categoriaService.delete(id);
        } catch (Exception ex) {
             return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}