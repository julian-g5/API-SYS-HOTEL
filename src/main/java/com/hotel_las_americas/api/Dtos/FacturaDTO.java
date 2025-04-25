package com.hotel_las_americas.api.Dtos;
import com.hotel_las_americas.api.Entities.Cliente;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.hotel_las_americas.api.Entities.Factura;import java.util.UUID;
import lombok.AllArgsConstructor;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FacturaDTO {
private String consecutivo ;
private Cliente cliente ;
private String moneda ;

private UUID id ;
private String formaDePago ;
private String medioDePago ;
private String xmlUbl ;
private String cufe ;
public FacturaDTO(Factura factura) {
this.consecutivo = factura.getConsecutivo();
this.cliente = factura.getCliente();
this.moneda = factura.getMoneda();

this.id = factura.getId();
this.formaDePago = factura.getFormaDePago();
this.medioDePago = factura.getMedioDePago();
this.xmlUbl = factura.getXmlUbl();
this.cufe = factura.getCufe();}
 
public static FacturaDTO fromEntity(Factura factura) {
        return new FacturaDTO(factura);
    }
}