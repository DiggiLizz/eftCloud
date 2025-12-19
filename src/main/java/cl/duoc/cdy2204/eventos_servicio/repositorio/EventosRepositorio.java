package cl.duoc.cdy2204.eventos_servicio.repositorio;

import cl.duoc.cdy2204.eventos_servicio.dominio.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventosRepositorio extends JpaRepository<Evento,Long>{}
