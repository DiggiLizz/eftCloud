package cl.duoc.cdy2204.eventos_servicio.dominio;

import jakarta.persistence.*;
@Entity @Table(name="bandeja_entrada")
public class BandejaEntrada {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private Long ticketId; @Lob private String payloadJson;
    public Long getId(){return id;} public Long getTicketId(){return ticketId;}
    public void setTicketId(Long ticketId){this.ticketId=ticketId;}
    public String getPayloadJson(){return payloadJson;} public void setPayloadJson(String payloadJson){this.payloadJson=payloadJson;}
}
