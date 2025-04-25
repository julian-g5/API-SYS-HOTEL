/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hotel_las_americas.api.Entities;


import com.hotel_las_americas.api.Enums.Tipo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.ColumnDefault;


/**
 *
 * @author julianB
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "habitaciones")
public class Habitacion {
    @Id
    @Column(name="id")
    private String id;
    @Enumerated(EnumType.STRING)
    private Tipo Tipo;         
    @Column(name="capacidad",nullable = false)
    private Integer capacidad;
    @Column(name="imagenURL")
    private String imagenURL;
    @Column(name="bloque",nullable = false)
    private String bloque;
    @Column(name="piso",nullable = false)
    private int piso;
    @Column(name="numero",nullable = false)
    private int numero;
    @Column()
    private Boolean libre;
    
    @Column()
    private Boolean enServicio;
    
    // poner numero de camas 
    //tpos de cama 
    
    
    
    @PrePersist
    protected  void  onCreate(){
       if(getId()==null){
           setId(getBloque()+getNumero());
       } 
       if(getCapacidad()!=null){
           if (getCapacidad()==1) {
               setTipo(Tipo.SENCILLA);
           }else if(getCapacidad()==2){
               setTipo(Tipo.DOBLE);
           }else if(getCapacidad()>2){
               setTipo(Tipo.FAMILIAR);
           }
           if(libre== null){
               libre=true;
           }
           if(enServicio== null){
               enServicio=true;
           }
       } 
       
    }
    
    
    
    
}
