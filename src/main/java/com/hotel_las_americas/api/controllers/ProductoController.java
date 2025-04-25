package com.hotel_las_americas.api.controllers;

import com.hotel_las_americas.api.Dtos.ProductoDTO;
import com.hotel_las_americas.api.Entities.Producto;
import com.hotel_las_americas.api.services.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping
    public ResponseEntity<List<Producto>> listarProductos() {
        List<Producto> productos = productoService.getProductos();
        return ResponseEntity.ok(productos);
    }

    @GetMapping("getById/{id}")
    public ResponseEntity<ProductoDTO> getById(@PathVariable Long id) {
        Optional<Producto> producto = productoService.getById(id);
        if(producto.isEmpty()){
           return ResponseEntity.notFound().build();
        }else{
            Producto user= producto.get(); 
            ProductoDTO nuevoProducto = ProductoDTO.fromEntity(user);
            return ResponseEntity.ok(nuevoProducto);
        }
    }

    @PostMapping("/save")
    public ResponseEntity<ProductoDTO> crearProducto(@RequestBody Producto producto) {
        ProductoDTO nuevoProducto = ProductoDTO.fromEntity(producto);
        return ResponseEntity.ok(nuevoProducto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoDTO> actualizarProducto( @RequestBody Producto producto) {
        Producto productoActualizado;
        try {
            productoActualizado = productoService.save( producto);
            ProductoDTO userDto= ProductoDTO.fromEntity(productoActualizado); 
            return ResponseEntity.ok(userDto);
        } catch (Exception ex) {
           return ResponseEntity.badRequest().build();
        }
            
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        try {
            productoService.delete(id);
        } catch (Exception ex) {
             return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}