/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hotel_las_americas.api.Dtos;

import com.hotel_las_americas.api.Entities.Rol;
import com.hotel_las_americas.api.Enums.RolName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author julianB
 */
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NewUserDto {
   private String userName;
   private String password;
   private RolName rolName;

    public String getUserName() {
        return userName; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public CharSequence getPassword() {
        return  password; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public RolName getRolName() {
        return  rolName; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
   
}
