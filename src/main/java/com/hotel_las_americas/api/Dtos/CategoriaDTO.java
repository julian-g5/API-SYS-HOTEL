package com.hotel_las_americas.api.Dtos;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.hotel_las_americas.api.Entities.Categoria;
import lombok.AllArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CategoriaDTO {

    private String descripcion;
    private Integer id;
    private String identificador;

    public CategoriaDTO(Categoria categoria) {
        this.descripcion = categoria.getDescripcion();
        this.id = categoria.getId();
        this.identificador = categoria.getIdentificador();
    }

    public static CategoriaDTO fromEntity(Categoria categoria) {
        return new CategoriaDTO(categoria);

    }
}
