/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hotel_las_americas.api.services;

import com.hotel_las_americas.api.Entities.Rol;
import com.hotel_las_americas.api.Enums.RolName;
import com.hotel_las_americas.api.Repositories.IRolRepo;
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
public class RolService {
     @Autowired
     IRolRepo iRolRepo;
    public List<Rol> getRols() {
       return iRolRepo.findAll();// Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public Optional<Rol> getById(Integer id) {
        return  iRolRepo.findById(id);// Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public Rol save(Rol rol) {
        return  iRolRepo.save(rol); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void delete(Integer id) {
        iRolRepo.deleteById(id); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public Rol getByRolName(RolName rolName) {
        return iRolRepo.getByRolName(rolName); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
