package cl.duoc.cdy2204.eventos_servicio.repositorio;

import cl.duoc.cdy2204.eventos_servicio.dominio.ResumenArchivo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ResumenesRepositorio extends JpaRepository<ResumenArchivo,Long>{
  Optional<ResumenArchivo> findByTicketId(Long ticketId);
}
