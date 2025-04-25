package com.hotel_las_americas.api.Dtos;
import com.hotel_las_americas.api.Entities.Cliente;
import com.hotel_las_americas.api.Entities.Habitacion;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.hotel_las_americas.api.Entities.Hospedaje;import com.hotel_las_americas.api.Enums.Tarifa;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class HospedajeDTO {
private Cliente cliente ;
private LocalDateTime fechaIngreso ;
private Tarifa tarifa ;
private BigDecimal precio ;
private LocalDateTime fechaSalida ;

private UUID id ;
private Integer nDias ;
private String observacion ;
private Habitacion habitacion ;

public HospedajeDTO(Hospedaje hospedaje) {
this.cliente = hospedaje.getCliente();
this.fechaIngreso = hospedaje.getFechaIngreso();
this.tarifa = hospedaje.getTarifa();this.precio = hospedaje.getPrecio();this.fechaSalida = hospedaje.getFechaSalida();

this.nDias = hospedaje.getNDias();this.observacion = hospedaje.getObservacion();this.habitacion = hospedaje.getHabitacion();}
 
public static HospedajeDTO fromEntity(Hospedaje hospedaje) {
        return new HospedajeDTO(hospedaje);
    }
}