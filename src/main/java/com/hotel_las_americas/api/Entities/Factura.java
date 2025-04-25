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
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;
import org.hibernate.annotations.JdbcTypeCode;


/**
 *
 * @author julianB
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "facturas")
public class Factura {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @JdbcTypeCode(Types.VARCHAR)        
    private UUID id;

    @Column(nullable = false, length = 20)
    private String consecutivo;

    @Column(name = "forma_de_pago", nullable = false, length = 45)
    private String formaDePago;

    @Column(nullable = false, length = 20)
    private String moneda;

    @Column(name = "medio_de_pago", length = 45)
    private String medioDePago;

    @Column(name = "xml_ubl", length = 100)
    private String xmlUbl;
    
    @Column(length = 100)
    private String cufe;
    @JoinColumn(name = "cliente_id", nullable = false)
    @ManyToOne
    private Cliente cliente;
    @JoinColumn(name = "usuario_id", nullable = false)
    @ManyToOne
    private Usuario usuario;
    
    
}
