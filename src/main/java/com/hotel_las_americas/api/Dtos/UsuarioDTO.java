package com.hotel_las_americas.api.Dtos;

import com.hotel_las_americas.api.Entities.Rol;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.hotel_las_americas.api.Entities.Usuario;
import java.util.UUID;
import lombok.AllArgsConstructor;


@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioDTO {

    private String password;
    private UUID id;
    private String userName;
    private Rol rol;
    private Boolean activo;

    public UsuarioDTO(String password, String userName, Rol rol, Boolean activo) {
        this.password = password;
        this.userName = userName;
        this.rol = rol;
        this.activo = activo;

    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public UsuarioDTO(Usuario usuario) {
        this.password = usuario.getPassword();
        this.id = usuario.getId();
        this.userName = usuario.getUserName();
        this.rol = usuario.getRol();
        this.activo = usuario.getActivo();

    }

    public static UsuarioDTO fromEntity(Usuario usuario) {
        return new UsuarioDTO(usuario);
    }
}
