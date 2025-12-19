package cl.duoc.cdy2204.eventos_servicio.controller;

import cl.duoc.cdy2204.eventos_servicio.dominio.BandejaEntrada;
import cl.duoc.cdy2204.eventos_servicio.repositorio.BandejaEntradaRepositorio;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController @RequestMapping("/api/colas")
public class ColaController {
  private final BandejaEntradaRepositorio bandeja; private final ObjectMapper om = new ObjectMapper();
  public ColaController(BandejaEntradaRepositorio b){this.bandeja=b;}
  // metodo para hacer post (POST)
  @PostMapping("/consumir")
  public ResponseEntity<?> consumir(@RequestBody Map<String,Object> mensaje){
    BandejaEntrada be = new BandejaEntrada();
    Object id = mensaje.get("ticketId"); if(id!=null){ be.setTicketId(Long.valueOf(id.toString())); }
    try{ be.setPayloadJson(om.writeValueAsString(mensaje)); } catch(Exception ignored){}
    bandeja.save(be); return ResponseEntity.accepted().build();
  }
}
