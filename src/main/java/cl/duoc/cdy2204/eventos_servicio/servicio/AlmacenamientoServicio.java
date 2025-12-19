package cl.duoc.cdy2204.eventos_servicio.servicio;

import java.io.InputStream;
public interface AlmacenamientoServicio {
  void subir(String clave, InputStream contenido, long largo, String tipoContenido);
  InputStream descargar(String clave);
  void eliminar(String clave);
  void copiar(String claveOrigen, String claveDestino);
}
