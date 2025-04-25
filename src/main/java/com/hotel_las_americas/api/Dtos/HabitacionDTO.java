package com.hotel_las_americas.api.Dtos;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.hotel_las_americas.api.Entities.Habitacion;
import com.hotel_las_americas.api.Enums.Tipo;
import lombok.AllArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class HabitacionDTO {

    private int piso;
    private Tipo Tipo;
    private int numero;
    private String id;
    private Boolean libre;
    private String bloque;
    private Integer capacidad;
    private String imagenURL;
    private Boolean enServicio;

    public HabitacionDTO(Habitacion habitacion) {
        this.piso = habitacion.getPiso();
        this.Tipo = habitacion.getTipo();
        this.numero = habitacion.getNumero();
        this.id = habitacion.getId();
        this.libre = habitacion.getLibre();
        this.bloque = habitacion.getBloque();
        this.capacidad = habitacion.getCapacidad();
        this.imagenURL = habitacion.getImagenURL();
        this.enServicio = habitacion.getEnServicio();
    }

    public static HabitacionDTO fromEntity(Habitacion habitacion) {
        return new HabitacionDTO(habitacion);
    }
}
