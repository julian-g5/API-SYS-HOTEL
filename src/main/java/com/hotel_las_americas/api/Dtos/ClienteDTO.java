package com.hotel_las_americas.api.Dtos;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.hotel_las_americas.api.Entities.Cliente;import com.hotel_las_americas.api.Enums.Genero;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ClienteDTO {
private String apellidos ;
private LocalDate fechaNacimiento ;
private Genero genero ;
private String ciudadProcedencia ;
private String correo ;
private String nTelefono ;
private LocalDate ultimaVisita ;
private Long id ;
private String profesion ;
private String nIdentificacion ;
private String nombres ;
public ClienteDTO(Cliente cliente) {
    
this.nombres = cliente.getNombres();
  this.apellidos = cliente.getApellidos();
    this.fechaNacimiento = cliente.getFechaNacimiento();
    this.genero = cliente.getGenero();
this.ciudadProcedencia = cliente.getCiudadProcedencia();
    this.correo = cliente.getCorreo();
this.nTelefono = cliente.getNTelefono();
this.ultimaVisita = cliente.getUltimaVisita();
this.id = cliente.getId();this.profesion = cliente.getProfesion();
this.nIdentificacion = cliente.getNIdentificacion();
}public static ClienteDTO fromEntity(Cliente cliente) {
        return new ClienteDTO(cliente);
}
}   