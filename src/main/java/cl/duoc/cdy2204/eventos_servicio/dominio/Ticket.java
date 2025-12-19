package cl.duoc.cdy2204.eventos_servicio.dominio;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity @Table(name="tickets")
public class Ticket {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private Long eventoId; private String usuarioId; private int cantidad;
    private BigDecimal precioUnitario; private BigDecimal precioTotal;
    private OffsetDateTime creadoEn = OffsetDateTime.now();

    //getter
    public Long getId(){
        return id;
    }
    public Long getEventoId(){
        return eventoId;
    }

    //setter
    public void setEventoId(Long eventoId){
        this.eventoId=eventoId;}
    public String getUsuarioId(){
        return usuarioId;
    }
    public void setUsuarioId(String usuarioId){
        this.usuarioId=usuarioId;
    }

    public int getCantidad(){return cantidad;}
    
    public void setCantidad(int cantidad){
        this.cantidad=cantidad;
    }

    public BigDecimal getPrecioUnitario(){
        return precioUnitario;

    }
    
    public void setPrecioUnitario(BigDecimal p){
        this.precioUnitario=p;

    }
    
    public BigDecimal getPrecioTotal(){
        return precioTotal;
    }
    public void setPrecioTotal(BigDecimal p){
        this.precioTotal=p;
    }
    
    public OffsetDateTime getCreadoEn(){
        return creadoEn;

    }
}
