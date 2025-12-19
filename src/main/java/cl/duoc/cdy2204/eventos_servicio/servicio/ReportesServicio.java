package cl.duoc.cdy2204.eventos_servicio.servicio;

import cl.duoc.cdy2204.eventos_servicio.dominio.Ticket;
import cl.duoc.cdy2204.eventos_servicio.repositorio.TicketsRepositorio;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
public class ReportesServicio {
    private final TicketsRepositorio repo;
    public ReportesServicio(TicketsRepositorio repo){this.repo=repo;}
    public Map<String,Object> porEvento(Long eventoId){
        return repo.findAll().stream().filter(t->t.getEventoId().equals(eventoId))
        .reduce(new HashMap<>(Map.of("eventoId",eventoId,"ordenes",0,"entradas",0,"recaudado", BigDecimal.ZERO)),
            (acc,t)->{ acc.put("ordenes",((Integer)acc.get("ordenes"))+1);
                    acc.put("entradas",((Integer)acc.get("entradas"))+t.getCantidad());
                    acc.put("recaudado",((BigDecimal)acc.get("recaudado")).add(t.getPrecioTotal()));
                    return acc; },
            (a,b)->a);
    }
}