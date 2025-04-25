/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hotel_las_americas.api.services;

import com.hotel_las_americas.api.Entities.Habitacion;
import com.hotel_las_americas.api.Repositories.IHabitacionRepo;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author julianB
 */
@Service
public class HabitacionService {
   
    @Autowired
    IHabitacionRepo iHabitacionRepo;

    public List<Habitacion> getHabitaciones() {
        
        return iHabitacionRepo.findAll();
    }

    public Optional<Habitacion> getById(String id) {
        return iHabitacionRepo.findById(id);
    }

    public Habitacion save(Habitacion habitacion) throws Exception {
        return iHabitacionRepo.save(habitacion);
    }
    
    public List<Habitacion> finByLibre(Boolean libre){
       return iHabitacionRepo.findByLibre(libre);
    }
    public List<Habitacion> finByEnServicio(Boolean enServicio){
       return iHabitacionRepo.findByEnServicio(enServicio);
    }
    public void delete(String id) throws Exception {
         iHabitacionRepo.deleteById(id);
    }
    public void delete(Habitacion habitacion){
        iHabitacionRepo.delete(habitacion);
    } 
    
     
}
