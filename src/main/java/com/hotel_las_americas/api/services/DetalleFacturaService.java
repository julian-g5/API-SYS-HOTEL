/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hotel_las_americas.api.services;

import com.hotel_las_americas.api.Entities.DetalleFactura;
import com.hotel_las_americas.api.Repositories.IDetalleFacturaRepo;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author julianB
 */
@Service
public class DetalleFacturaService {
   @Autowired
   IDetalleFacturaRepo detalleFacturaRepo;

    List<DetalleFactura> getDetalleFacturas() {
      return detalleFacturaRepo.findAll();  // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    Optional<DetalleFactura> getById(UUID id) {
        return  detalleFacturaRepo.findById(id); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    DetalleFactura save(DetalleFactura detallefactura) {
       return detalleFacturaRepo.save(detallefactura); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void delete(UUID id) throws Exception{
          detalleFacturaRepo.deleteById(id); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }  
}
