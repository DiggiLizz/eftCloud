package cl.duoc.cdy2204.eventos_servicio.dominio;

import jakarta.persistence.*;
@Entity @Table(name="resumenes_archivo")
public class ResumenArchivo {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private Long ticketId; private String claveS3; private String estado; // LOCAL, SUBIDO, MODIFICADO
    public Long getId(){return id;} public Long getTicketId(){return ticketId;}
    public void setTicketId(Long ticketId){this.ticketId=ticketId;}
    public String getClaveS3(){return claveS3;} public void setClaveS3(String claveS3){this.claveS3=claveS3;}
    public String getEstado(){return estado;} public void setEstado(String estado){this.estado=estado;}
}
