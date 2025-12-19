package cl.duoc.cdy2204.eventos_servicio.controller;

import cl.duoc.cdy2204.eventos_servicio.dominio.ResumenArchivo;
import cl.duoc.cdy2204.eventos_servicio.repositorio.ResumenesRepositorio;
import cl.duoc.cdy2204.eventos_servicio.servicio.AlmacenamientoServicio;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;


@RestController @RequestMapping("/api/archivos")
public class AlmacenamientoController {
  private final AlmacenamientoServicio almacenamiento; private final ResumenesRepositorio resumenes;

  public AlmacenamientoController(AlmacenamientoServicio a, ResumenesRepositorio r){
    this.almacenamiento=a; this.resumenes=r;
  }

  // metodo para actualizar (PUT) - subir archivo inicial a S3
  @PutMapping("/{ticketId}")
  public ResponseEntity<?> subir(@PathVariable Long ticketId, @RequestParam String clave){
    ResumenArchivo ra = resumenes.findByTicketId(ticketId).orElseThrow();
    almacenamiento.subir(clave, InputStream.nullInputStream(), 0, "text/plain");
    ra.setClaveS3(clave); ra.setEstado("SUBIDO"); resumenes.save(ra);
    return ResponseEntity.accepted().build();
  }

  // metodo para actualizar (PUT) - modificar/renombrar en S3
  @PutMapping("/{ticketId}/modificar")
  public ResponseEntity<?> modificar(@PathVariable Long ticketId, @RequestParam String nuevaClave){
    ResumenArchivo ra = resumenes.findByTicketId(ticketId).orElseThrow();
    almacenamiento.copiar(ra.getClaveS3(), nuevaClave); ra.setClaveS3(nuevaClave); ra.setEstado("MODIFICADO"); resumenes.save(ra);
    return ResponseEntity.ok().build();
  }

  // metodo para obtener (GET)
  @GetMapping("/{ticketId}")
  public ResponseEntity<byte[]> descargar(@PathVariable Long ticketId){
    ResumenArchivo ra = resumenes.findByTicketId(ticketId).orElseThrow();
    try(InputStream is = almacenamiento.descargar(ra.getClaveS3()); ByteArrayOutputStream bos = new ByteArrayOutputStream()){
      is.transferTo(bos); return ResponseEntity.ok().contentType(MediaType.APPLICATION_OCTET_STREAM).body(bos.toByteArray());
    } catch(Exception e){ return ResponseEntity.status(404).build(); }
  }
  
  // metodo para eliminar (DELETE)
  @DeleteMapping("/{ticketId}")
  public ResponseEntity<?> eliminar(@PathVariable Long ticketId){
    ResumenArchivo ra = resumenes.findByTicketId(ticketId).orElseThrow();
    almacenamiento.eliminar(ra.getClaveS3()); resumenes.delete(ra); return ResponseEntity.noContent().build();
  }
}
