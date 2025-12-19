package cl.duoc.cdy2204.eventos_servicio.servicio;

import cl.duoc.cdy2204.eventos_servicio.dominio.ResumenArchivo;
import cl.duoc.cdy2204.eventos_servicio.dominio.Ticket;
import cl.duoc.cdy2204.eventos_servicio.repositorio.ResumenesRepositorio;
import cl.duoc.cdy2204.eventos_servicio.repositorio.TicketsRepositorio;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.*;
import java.util.Map;

@Service
public class TicketsServicio {
    private final TicketsRepositorio tickets;
    private final ResumenesRepositorio resumenes;
    private final RabbitTemplate mq;

    private final Path rutaEfs = Paths.get(System.getenv().getOrDefault("EFS_PATH","/mnt/efs/tickets"));
    public static final String COLA_PRINCIPAL = "colas.tickets.principal";
    public static final String COLA_DLQ = "colas.tickets.dlq";

    public TicketsServicio(TicketsRepositorio t, ResumenesRepositorio r, RabbitTemplate mq){
        this.tickets = t; this.resumenes = r; this.mq = mq;
    }

    // metodo para hacer post (POST)
    public Ticket crearTicket(Long eventoId, String usuarioId, int cantidad, BigDecimal precioUnitario){
        // WHY: precio negativo => enviar a DLQ y rechazar
        if (precioUnitario != null && precioUnitario.compareTo(BigDecimal.ZERO) < 0) {
        mq.convertAndSend(COLA_DLQ, Map.of(
            "motivo", "PRECIO_NEGATIVO",
            "eventoId", eventoId,
            "usuarioId", usuarioId,
            "cantidad", cantidad,
            "precioUnitario", String.valueOf(precioUnitario)
        ));
        throw new IllegalArgumentException("Precio unitario negativo");
        }

        Ticket tk = new Ticket();
        tk.setEventoId(eventoId);
        tk.setUsuarioId(usuarioId);
        tk.setCantidad(cantidad);
        tk.setPrecioUnitario(precioUnitario);
        tk.setPrecioTotal(precioUnitario.multiply(BigDecimal.valueOf(cantidad)));

        Ticket guardado = tickets.save(tk);

        try {
        Files.createDirectories(rutaEfs);
        escribirResumen(guardado);
        } catch(IOException e){
        throw new RuntimeException("No se pudo generar archivo de resumen", e);
        }

        try {
        mq.convertAndSend(COLA_PRINCIPAL, Map.of("ticketId", guardado.getId(), "usuarioId", usuarioId));
        } catch(Exception ex){
        mq.convertAndSend(COLA_DLQ, Map.of("ticketId", guardado.getId(), "motivo", "PUBLICACION_FALLIDA"));
        }
        return guardado;
    }

    private void escribirResumen(Ticket t) throws IOException {
        Path f = rutaEfs.resolve("resumen-"+t.getId()+".txt");
        try(BufferedWriter bw = Files.newBufferedWriter(f)){
        bw.write("TICKET "+t.getId()
            +" | evento="+t.getEventoId()
            +" | cant="+t.getCantidad()
            +" | unit="+t.getPrecioUnitario()
            +" | total="+t.getPrecioTotal());
        }
        ResumenArchivo ra = new ResumenArchivo();
        ra.setTicketId(t.getId());
        ra.setEstado("LOCAL");
        ra.setClaveS3("");
        resumenes.save(ra);
    }
    }