package cl.duoc.cdy2204.eventos_servicio.controller;

import cl.duoc.cdy2204.eventos_servicio.servicio.ReportesServicio;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController @RequestMapping("/api/reportes")
public class ReportesController {
  private final ReportesServicio servicio; public ReportesController(ReportesServicio s){this.servicio=s;}
  // metodo para obtener (GET)
  @GetMapping("/eventos/{eventoId}") public Map<String,Object> porEvento(@PathVariable Long eventoId){ return servicio.porEvento(eventoId); }
}
