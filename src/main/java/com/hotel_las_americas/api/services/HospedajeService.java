/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hotel_las_americas.api.services;

import com.hotel_las_americas.api.Entities.Cliente;
import com.hotel_las_americas.api.Entities.Habitacion;
import com.hotel_las_americas.api.Entities.Hospedaje;
import com.hotel_las_americas.api.Entities.Usuario;
import com.hotel_las_americas.api.Repositories.IHospedajeRepo;
import java.time.LocalDateTime;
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
public class HospedajeService {

    @Autowired
    IHospedajeRepo hospedajeRepo;

    public List<Hospedaje> getHospedajes() {
        return hospedajeRepo.findAll();
    }

    public Optional<Hospedaje> getById(UUID id) {
        return hospedajeRepo.findById(id);
    }

    public Hospedaje save(Hospedaje categoria) throws Exception {
        return hospedajeRepo.save(categoria);
    }

    public List<Hospedaje> finByClienteId(Long clienteId) {
        return hospedajeRepo.findByClienteId(clienteId);
    }

    public List<Hospedaje> finByCliente(Cliente cliente) {
        return hospedajeRepo.findByCliente(cliente);
    }

    public List<Hospedaje> finByUsuarioId(UUID usuarioId) {
        return hospedajeRepo.findByUsuarioId(usuarioId);
    }

    public List<Hospedaje> finByCliente(Usuario usuario) {
        return hospedajeRepo.findByUsuario(usuario);
    }

    public List<Hospedaje> finByHabitacionId(String habitacionId) {
        return hospedajeRepo.findByHabitacionId(habitacionId);
    }

    public List<Hospedaje> finByHabitacion(Habitacion habitacion) {
        return hospedajeRepo.findByHabitacion(habitacion);
    }
    
    public List<Hospedaje> finByHabitacionAndClienteId(String habitacionId ,Long clienteId) {
        return hospedajeRepo.findByClienteIdAndHabitacionId( clienteId,habitacionId);
    }
    
    public List<Hospedaje> finByUsuarioAndClienteId(UUID usuarioId ,Long clienteId) {
        return hospedajeRepo.findByUsuarioIdAndClienteId(usuarioId, clienteId);
    }
    

    public void delete(UUID id) throws Exception {
        hospedajeRepo.deleteById(id);
    }

    public List<Hospedaje> findByFechaIngreso(LocalDateTime fechaIngreso) {
        return hospedajeRepo.findByFechaIngreso(fechaIngreso);
    }

    public List<Hospedaje> findByFechaSalida(LocalDateTime fechaSalida) {
        
        return hospedajeRepo.findByFechaSalida(fechaSalida);
    }
    

}
