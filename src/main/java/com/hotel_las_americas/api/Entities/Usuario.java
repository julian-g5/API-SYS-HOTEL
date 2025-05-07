/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hotel_las_americas.api.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.sql.Types;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;

/**
 *
 * @author julianB
 */
@Entity
@Table(name="usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @JdbcTypeCode(Types.VARCHAR)        
    private UUID id;
    @Column(name = "user_name",unique = true,length = 50)
    private String userName;
    @Column(name = "password",length = 255)
    private String password;
  
    private Boolean activo;
    @JoinColumn(name = "roles_id")
    @ManyToOne
    private Rol rol;

    public Usuario(String userName, String password, Rol rol, Boolean activo) {
        this.userName = userName;
        this.password = password;
        this.activo = activo;
        this.rol = rol;
    }
    
}
