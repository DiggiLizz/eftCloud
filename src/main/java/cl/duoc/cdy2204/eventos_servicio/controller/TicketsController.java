package cl.duoc.cdy2204.eventos_servicio.controller;

import cl.duoc.cdy2204.eventos_servicio.dominio.ResumenArchivo;
import cl.duoc.cdy2204.eventos_servicio.dominio.Ticket;
import cl.duoc.cdy2204.eventos_servicio.repositorio.ResumenesRepositorio;
import cl.duoc.cdy2204.eventos_servicio.servicio.TicketsServicio;
import cl.duoc.cdy2204.eventos_servicio.dto.CrearTicketRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController @RequestMapping("/api/tickets")
public class TicketsController {
  private final TicketsServicio servicio; private final ResumenesRepositorio resumenes;
  public TicketsController(TicketsServicio s, ResumenesRepositorio r){this.servicio=s; this.resumenes=r;}
  // metodo para hacer post (POST)
  @PostMapping
  public Map<String,Object> crear(@RequestBody CrearTicketRequest req){
    Ticket t = servicio.crearTicket(req.eventoId(), req.usuarioId(), req.cantidad(), req.precioUnitario());
    return Map.of("ticketId",t.getId(),"eventoId",t.getEventoId(),"cantidad",t.getCantidad(),
                  "precioUnitario",t.getPrecioUnitario(),"precioTotal",t.getPrecioTotal());
  }
  // metodo para obtener (GET)
  @GetMapping("/{id}/descargar")
  public ResponseEntity<?> descargar(@PathVariable Long id){
    ResumenArchivo ra = resumenes.findByTicketId(id).orElseThrow();
    return ResponseEntity.ok(Map.of("ticketId",id,"claveS3",ra.getClaveS3(),"estado",ra.getEstado()));
  }
}
