package com.hotel_las_americas.api.Dtos;import com.hotel_las_americas.api.Entities.Categoria;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.hotel_las_americas.api.Entities.Producto;import java.math.BigDecimal;
import lombok.AllArgsConstructor;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductoDTO {
private String descripcion ;
private BigDecimal precio ;
private Categoria categoria ;
private Long id ;
private Integer stock ;
private String nombre ;
public ProductoDTO(Producto producto) {
     this.descripcion = producto.getDescripcion();
this.precio = producto.getPrecio();this.categoria = producto.getCategoria();
this.id = producto.getId();
this.stock = producto.getStock();
this.nombre = producto.getNombre();
}
 
public static ProductoDTO fromEntity(Producto producto) {
        return new ProductoDTO(producto);
   }}