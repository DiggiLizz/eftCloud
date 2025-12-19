package cl.duoc.cdy2204.eventos_servicio.dominio;

import jakarta.persistence.*; import java.math.BigDecimal; import java.time.LocalDate;

@Entity @Table(name="eventos")
public class Evento {

    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private String nombre;
    private LocalDate fecha;
    private BigDecimal precio;

    public Long getId(){
        return id;
    }
    
    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre=nombre;
    }

    public LocalDate getFecha(){
        return fecha;
    }
    
    public void setFecha(LocalDate fecha){
        this.fecha=fecha;
    }

    public BigDecimal getPrecio(){
        return precio;
    }
    public void setPrecio(BigDecimal precio){
        this.precio=precio;}
}