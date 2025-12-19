package cl.duoc.cdy2204.eventos_servicio.servicio;

import cl.duoc.cdy2204.eventos_servicio.dominio.Evento;
import cl.duoc.cdy2204.eventos_servicio.repositorio.EventosRepositorio;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EventosServicio {
    private final EventosRepositorio repo;
    public EventosServicio(EventosRepositorio repo){this.repo=repo;}
    public List<Evento> listar(){return repo.findAll();}
    public Evento crear(Evento e){return repo.save(e);}
}
