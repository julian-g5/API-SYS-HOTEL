package com.hotel_las_americas.api.Dtos;import com.hotel_las_americas.api.Entities.Rol;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.hotel_las_americas.api.Entities.Usuario;import java.util.UUID;
import lombok.AllArgsConstructor;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioDTO {
private String password ;
private UUID id ;
private String userName ;
private Rol rol ;
private Boolean activo ;
public UsuarioDTO(Usuario usuario) {
    this.password = usuario.getPassword();
this.id = usuario.getId();
this.userName = usuario.getUserName();
this.rol = usuario.getRol();this.activo = usuario.getActivo();
 
}public static UsuarioDTO fromEntity(Usuario usuario) {
        return new UsuarioDTO(usuario);
    }
}