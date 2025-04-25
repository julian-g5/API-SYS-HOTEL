/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hotel_las_americas.api.services;

import com.hotel_las_americas.api.Entities.Categoria;
import com.hotel_las_americas.api.Entities.Producto;
import com.hotel_las_americas.api.Repositories.IProductoRepo;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author julianB
 */
@Service
public class ProductoService {

    @Autowired
    IProductoRepo iProductoRepo;

    public List<Producto> getProducto() {
        return iProductoRepo.findAll();
    }

    public Optional<Producto> getById(Long id) {
        return iProductoRepo.findById(id);
    }

    public Producto save(Producto categoria) throws Exception {
        return iProductoRepo.save(categoria);
    }
    
    public List<Producto> finByClienteId(Integer categoriaId){
       return iProductoRepo.findByCategoriaId(categoriaId);
    }
    public void delete(Long id) throws Exception {
         iProductoRepo.deleteById(id);
    }

    public List<Producto> getProductos() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    

}
