package com.hotel_las_americas.api.Dtos;import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.hotel_las_americas.api.Entities.Rol;import com.hotel_las_americas.api.Enums.RolName;
import lombok.AllArgsConstructor;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RolDTO {
private String descripcion ;
private int id ;
private RolName rolName ;
public RolDTO(Rol rol) {
   this.descripcion = rol.getDescripcion();
    this.id = rol.getId();
    this.rolName = rol.getRolName(); 
}public static RolDTO fromEntity(Rol rol) {
    
        return new RolDTO(rol);
    
 
}}