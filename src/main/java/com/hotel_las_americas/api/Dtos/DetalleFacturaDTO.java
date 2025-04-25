package com.hotel_las_americas.api.Dtos;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.hotel_las_americas.api.Entities.DetalleFactura;
import com.hotel_las_americas.api.Entities.Producto;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.AllArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DetalleFacturaDTO {

    private BigDecimal total;
    private BigDecimal iva;
    private BigDecimal subtotal;
    private UUID id;
    private Integer cantidad;
    private Producto producto;

    public DetalleFacturaDTO(DetalleFactura detallefactura) {
        this.total = detallefactura.getTotal();
        this.iva = detallefactura.getIva();
        this.subtotal = detallefactura.getSubtotal();
        this.id = detallefactura.getId();
        this.cantidad = detallefactura.getCantidad();
        this.producto = detallefactura.getProducto();

    }

    public static DetalleFacturaDTO fromEntity(DetalleFactura detallefactura) {
        return new DetalleFacturaDTO(detallefactura);
    }
}
