package com.hotel_las_americas.api.Entities;

import java.time.LocalDate;

import com.hotel_las_americas.api.Enums.Genero;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;



@NoArgsConstructor
@Data
@AllArgsConstructor
@Builder
@Entity
@Table(name="clientes")
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "n_identificacion", nullable = false, length = 15, unique = true)
    private String nIdentificacion;

    @Column(nullable = false, length = 50)
    private String nombres;

    @Column(nullable = false, length = 25)
    private String apellidos;

    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;

    @Column(name = "profesion",length = 45)
    private String profesion;

    @Enumerated(EnumType.STRING)
    @Column(name = "genero")
    private Genero genero;

    @Column(name = "ciudad_procedencia", nullable = false, length = 25)
    private String ciudadProcedencia;

    @Column(name = "n_telefono", length = 25)
    private String nTelefono;

    @Column(name = "correo")
    private String correo;

    @Column(name = "ultima_visita")
    private LocalDate ultimaVisita;

}

