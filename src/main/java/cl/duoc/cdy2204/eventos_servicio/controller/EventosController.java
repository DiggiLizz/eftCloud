package cl.duoc.cdy2204.eventos_servicio.controller;

import cl.duoc.cdy2204.eventos_servicio.dominio.Evento;
import cl.duoc.cdy2204.eventos_servicio.servicio.EventosServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/eventos")
public class EventosController {
    private final EventosServicio servicio;
    public EventosController(EventosServicio servicio){this.servicio=servicio;}
    // metodo para obtener (GET)
    @GetMapping public List<Evento> listar(){ return servicio.listar(); }
    // metodo para hacer post (POST)
    @PostMapping public ResponseEntity<Evento> crear(@RequestBody Evento e){ return ResponseEntity.ok(servicio.crear(e)); }
}
